package com.example.User.Service;
import com.example.User.Controller.BankController;
import com.example.User.DAO.UserAvatar;
import com.example.User.Model.*;
import com.example.User.Repository.*;
import com.mongodb.MongoException;
import org.bson.BsonBinarySubType;
import org.bson.types.Binary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;

@Validated
@Service
public class UserServiceImpl implements UserService{

    // AUTO WIRED START HERE
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CardRepository cardRepository;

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

    @Override
    public Card SaveCard(Card card) {
        return cardRepository.save(card);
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
    public Account getAccountById(String id) {
        if(accountRepository.findById(id).isPresent())
            return accountRepository.findById(id).get();
        else{
            throw new MongoException("Record not Found");
        }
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
