package com.example.User.Service;
import com.example.User.Model.Account;
import com.example.User.Model.Card;
import com.example.User.Model.User;
import com.example.User.Repository.AccountRepository;
import com.example.User.Repository.CardRepository;
import com.example.User.Repository.UserRepository;
import com.mongodb.MongoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CardRepository cardRepository;

    @Bean
    PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public User saveOrUpdateStudent(User user) {
        user.setPassword(this.getEncoder().encode(user.getPassword()));
        return userRepository.save(user);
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
