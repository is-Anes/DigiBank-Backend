package com.example.User.Service;
import com.example.User.Model.*;
import com.example.User.Repository.*;
import com.mongodb.MongoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
@Service
public class UserServiceImpl implements UserService{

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

    public Account getAccountByUserField(String user){
        return accountRepository.findByUser(user);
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
