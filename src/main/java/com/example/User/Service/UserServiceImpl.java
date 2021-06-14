package com.example.User.Service;
import com.example.User.DAO.TransactionDAO.TransactionDAO;
import com.example.User.Model.*;
import com.example.User.Repository.*;
import com.mongodb.MongoException;
import com.mongodb.client.model.Projections;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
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
//        Query query = new Query();
//        query.addCriteria(new Criteria().orOperator(Criteria.where("receiverAccountNumber").is(accountNumber),Criteria.where("senderAccountNumber").is(accountNumber)));
//        List<Transaction> users = mongoTemplate.find(query,Transaction.class);
        GroupOperation groupByCreatedAt = group("createdAt");
     //   ProjectionOperation groupByID = Aggregation.project("receiverAccountNumber", "Account._id");

      // GroupOperation groupByID = group("receiverAccountNumber").first("receiverAccountNumber").as("TransactionDetails.idTransaction");
        LookupOperation lookupOperation = LookupOperation.newLookup()
                .from("Account")
                .localField("senderAccountNumber")
                .foreignField("_id")
                .as("transactionDetails");
        Aggregation aggregation = newAggregation(
                l -> new Document("$lookup",
                        new Document("from", mongoTemplate.getCollectionName(Account.class))
                                .append("let", new Document("senderAccountNumber", new Document("$toObjectId", "$senderAccountNumber")))
                                .append("pipeline",
                                        Arrays.asList(new Document("$match",
                                                new Document("$expr",
                                                        new Document("$eq", Arrays.asList("$_id", "$$senderAccountNumber"))))))
                                .append("as", "transactionDetails")),
                groupByCreatedAt
        );


        System.out.println("aaaaaaa"+aggregation);
        AggregationResults<TransactionDAO> result = mongoTemplate.aggregate(
                aggregation, "Transactions", TransactionDAO.class);
        return result.getMappedResults();

    }

    public List<Transaction> queryTransaction(String accountNumber){
        Query query = new Query();
        query.addCriteria(new Criteria().orOperator(Criteria.where("receiverAccountNumber").is(accountNumber),Criteria.where("senderAccountNumber").is(accountNumber)));
        List<Transaction> users = mongoTemplate.find(query,Transaction.class);

        return users;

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
