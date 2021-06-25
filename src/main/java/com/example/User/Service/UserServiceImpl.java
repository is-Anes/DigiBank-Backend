package com.example.User.Service;
import com.example.User.DAO.BeneficiariesDAO.BeneficiariesDAO;
import com.example.User.DAO.BeneficiariesDAO.BeneficiariesDetails;
import com.example.User.DAO.TransactionDAO.TransactionDAO;
import com.example.User.Model.*;
import com.example.User.Repository.*;
import com.mongodb.MongoException;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Arrays;
import java.util.List;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Validated
@Service
public class UserServiceImpl implements UserService{

    private final MongoTemplate mongoTemplate;

    @Autowired
    public UserServiceImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    // AUTO WIRED START HERE
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;


    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BranchRepository branchRepository;

    @Autowired
    private BankRepository bankRepository;
    // AUTO WIRED ENDS HERE


    @Bean
    PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public Account SaveAccount(Account account) {
        return accountRepository.save(account);
    }

    public List<TransactionDAO> queryTransactions(String accountNumber){

        // Group transaction by date
        GroupOperation groupByCreatedAt = group("date"). push(SetOperators.SetUnion.arrayAsSet("$$transactionDetails")).as("transactionDetails");

        // map result to render
        ProjectionOperation projectionOperation =
                project()
                .and("amountSent").as("transactionDetails.amountTransaction")
                .and("_id").as("transactionDetails.idTransaction")
                        .and("userSender._id").as("transactionDetails.idSender")
                .and("userSender.firstName").as("transactionDetails.firstNameSender")
                .and("userSender.lastName").as("transactionDetails.lastNameSender")
                .and("userSender.avatar").as("transactionDetails.avatarSender")
                        .and("userReceiver._id").as("transactionDetails.idReceiver")
                .and("userReceiver.firstName").as("transactionDetails.firstNameReceiver")
                .and("userReceiver.lastName").as("transactionDetails.lastNameReceiver")
                .and("userReceiver.avatar").as("transactionDetails.avatarReceiver")
                .and("createdAt").as("date");

        Aggregation aggregation = newAggregation(

                // filter transaction by account number
                match(
                        new Criteria().orOperator(Criteria.where("receiverAccountNumber").is(accountNumber),Criteria.where("senderAccountNumber").is(accountNumber))
                ),

                // account sender
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(Account.class))
                                .append("let", new Document("senderAccountNumber", new Document("$toObjectId", "$senderAccountNumber")))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$eq", Arrays.asList("$_id", "$$senderAccountNumber"))))
                                        ))
                                .append("as", "transactionDetails")),

                // account receiver
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(Account.class))
                                .append("let", new Document("receiverAccountNumber", new Document("$toObjectId", "$receiverAccountNumber")))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$eq", Arrays.asList("$_id", "$$receiverAccountNumber"))))
                                        ))
                                .append("as", "receiverDetails")),

                // user receiver
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(User.class))
                                .append("let", new Document("userReceiverId",
                                        new Document("$map",
                                                new Document("input", "$receiverDetails")
                                                        .append("in",
                                                                new Document("$toObjectId", "$$this.user")
                                                        )
                                        )
                                ))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$in", Arrays.asList("$_id", "$$userReceiverId"))))
                                        ))
                                .append("as", "userReceiver")),

                // user sender
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(User.class))
                                .append("let", new Document("userId",
                                        new Document("$map",
                                                new Document("input", "$transactionDetails")
                                                        .append("in",
                                                                new Document("$toObjectId", "$$this.user")
                                                        )
                                        )))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$in", Arrays.asList("$_id", "$$userId"))))
                                        ))
                                .append("as", "userSender")),
                projectionOperation
             //   groupByCreatedAt
        );



        AggregationResults<TransactionDAO> result = mongoTemplate.aggregate(
                aggregation, "Transactions", TransactionDAO.class);
        return result.getMappedResults();

    }

    public List<TransactionDAO> listTransactionsAdmin(){

        // Group transaction by date
        GroupOperation groupByCreatedAt = group("date").push("transactionDetails").as("transactionDetails");

        // map result to render
        ProjectionOperation projectionOperation =
                project()
                        .and("amountSent").as("transactionDetails.amountTransaction")
                        .and("_id").as("transactionDetails.idTransaction")
                        .and("userSender.firstName").as("transactionDetails.firstNameSender")
                        .and("userSender.lastName").as("transactionDetails.lastNameSender")
                        .and("userSender.avatar").as("transactionDetails.avatarSender")
                        .and("userReceiver.firstName").as("transactionDetails.firstNameReceiver")
                        .and("userReceiver.lastName").as("transactionDetails.lastNameReceiver")
                        .and("userReceiver.avatar").as("transactionDetails.avatarReceiver")
                        .and("createdAt").as("date");

        Aggregation aggregation = newAggregation(

                // account sender
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(Account.class))
                                .append("let", new Document("senderAccountNumber", new Document("$toObjectId", "$senderAccountNumber")))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$eq", Arrays.asList("$_id", "$$senderAccountNumber"))))
                                        ))
                                .append("as", "transactionDetails")),

                // account receiver
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(Account.class))
                                .append("let", new Document("receiverAccountNumber", new Document("$toObjectId", "$receiverAccountNumber")))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$eq", Arrays.asList("$_id", "$$receiverAccountNumber"))))
                                        ))
                                .append("as", "receiverDetails")),

                // user receiver
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(User.class))
                                .append("let", new Document("userReceiverId",
                                        new Document("$map",
                                                new Document("input", "$receiverDetails")
                                                        .append("in",
                                                                new Document("$toObjectId", "$$this.user")
                                                        )
                                        )
                                ))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$in", Arrays.asList("$_id", "$$userReceiverId"))))
                                        ))
                                .append("as", "userReceiver")),

                // user sender
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(User.class))
                                .append("let", new Document("userId",
                                        new Document("$map",
                                                new Document("input", "$transactionDetails")
                                                        .append("in",
                                                                new Document("$toObjectId", "$$this.user")
                                                        )
                                        )
                                ))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$in", Arrays.asList("$_id", "$$userId"))))
                                        ))
                                .append("as", "userSender")),
                projectionOperation
        );



        AggregationResults<TransactionDAO> result = mongoTemplate.aggregate(
                aggregation, "Transactions", TransactionDAO.class);
        return result.getMappedResults();

    }

    public List<BeneficiariesDAO> listBeneficiaries(String id){

        // map result to render
        ProjectionOperation projectionOperation =
                project()
                        .and("beneficiariesDetials.accountNumber").as("beneficiariesDetials.accountNumber")
                        .and("beneficiariesDetials.branch").as("beneficiariesDetials.branch")
                        .and("userBeneficieries.firstName").as("beneficiariesDetials.firstName")
                        .and("userBeneficieries.lastName").as("beneficiariesDetials.lastName")
                        .and("userBeneficieries.avatar").as("beneficiariesDetials.avatar");

        Aggregation aggregation = newAggregation(

                // filter beneficiaries by id account
                match(
                        Criteria.where("_id").is(id)
                ),

                // account beneficiaries
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(Account.class))

                                .append("let", new Document("beneficiariesId",


                                        new Document("$map",
                                                new Document("input", "$beneficiaries")
                                                        .append("in",
                                                                new Document("$toObjectId", "$$this")
                                                        )
                                        )

                                       ))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$in", Arrays.asList("$_id", "$$beneficiariesId"))))
                                        ))
                                .append("as", "beneficiariesDetials")),

                // user receiver
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(User.class))
                                .append("let", new Document("userReceiverId",

                                        new Document("$map",
                                                new Document("input", "$beneficiariesDetials")
                                                        .append("in",
                                                                new Document("$toObjectId", "$$this.user")
                                                        )
                                        )
                                ))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$in", Arrays.asList("$_id", "$$userReceiverId"))))
                                        ))
                                .append("as", "userBeneficieries")),
                projectionOperation
        );



        AggregationResults<BeneficiariesDAO> result = mongoTemplate.aggregate(
                aggregation, "Account", BeneficiariesDAO.class);
        return result.getMappedResults();
    }

    @Override
    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }


    @Override
    public User getUserById(String id) {
        if(userRepository.findById(id).isPresent())
            return userRepository.findById(id).get();
        else{
            throw new MongoException("Record not Found");
        }
    }

    @Override
    public Branch getBranchByName(String bank) {
            return branchRepository.findBybank(bank);
    }



    @Override
    public boolean getUserByphoneNumber(String phoneNumber) {
        if(userRepository.existsByPhoneNumber(phoneNumber))
            return true;
        else{
            return false;
        }
    }

    @Override
    public List<User> getAccountByPendingUser(Boolean acountVerified) {
        return userRepository.findByacountVerified(acountVerified);
    }


    @Override
    public User getUserAsObjectByphoneNumber(String phoneNumber) {
        return userRepository.findByphoneNumber(phoneNumber);
    }



    @Override
    public Account getAccountById(String id) {
        if(accountRepository.findById(id).isPresent())
            return accountRepository.findById(id).get();
        else{
            throw new MongoException("Record not Found");
        }
    }

    @Override
    public Account getAccountByUser(String user) {
        return accountRepository.findByUser(user);
    }

    @Override
    public Transaction getTransactionByAccount(int senderAccountNumber) {
        return null;
    }

//    @Override
//    public List<Transaction> getTransactionByAccount(int senderAccountNumber) {
//        return transactionRepository.findBySenderAccountNumber(senderAccountNumber);
//    }

    public Account getAccountByUserField(String user){
        return accountRepository.findByUser(user);
    }

    @Override
    public Account getAccountByAccountNumber(String accountNumber) {
        return accountRepository.findByaccountNumber(accountNumber);
    }

    @Override
    public Branch saveBranch(Branch branch) {
        return  branchRepository.save(branch);
    }

    @Override
    public Bank saveBank(Bank bank) {
       return bankRepository.save(bank);
    }

    public User getAvatar(String id) {
        return userRepository.findById(id).get();
    }

//    public String addPhoto(UserAvatar userAvatar MultipartFile file) throws IOException {
//
//        userAvatar.setAvatar(
//                new Binary(BsonBinarySubType.BINARY, file.getBytes()));
//        User = userRepository.insert(photo); return user.getId();
//    }
//
//    public Photo getPhoto(String id) {
//        return photoRepo.findById(id).get();
//    }
//

}
