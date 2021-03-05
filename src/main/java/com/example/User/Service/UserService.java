package com.example.User.Service;

import com.example.User.Model.Account;
import com.example.User.Model.Card;
import com.example.User.Model.Transaction;
import com.example.User.Model.User;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface UserService {
    //Page<User> findAll(Pageable pageable);

    ResponseEntity<?> saveUser(User user);

   Account SaveAccount(Account account);

   Card SaveCard(Card card);

   Transaction saveTransaction(Transaction transaction);

    public User getUserById(String id);

    public Account getAccountById(String id);











}
