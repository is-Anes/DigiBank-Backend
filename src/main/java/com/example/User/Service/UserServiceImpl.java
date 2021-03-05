package com.example.User.Service;
import com.example.User.Model.Account;
import com.example.User.Model.Card;
import com.example.User.Model.Transaction;
import com.example.User.Model.User;
import com.example.User.Repository.AccountRepository;
import com.example.User.Repository.CardRepository;
import com.example.User.Repository.TransactionRepository;
import com.example.User.Repository.UserRepository;
import com.mongodb.MongoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.ConstraintViolationException;
import java.util.*;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Bean
    PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public ResponseEntity<Map<String, Object>> saveUser(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
           String PasswordVerif = user.getPassword();
           if(PasswordVerif.length() < 3){
               System.out.println("password too short");
               response.put("Error", "Password"+PasswordVerif+" is Too Short");
               return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
           }
           else{
               user.setPassword(this.getEncoder().encode(user.getPassword()));
               User userAdded = userRepository.save(user);
               return new ResponseEntity<>(response, HttpStatus.OK);
           }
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


}
