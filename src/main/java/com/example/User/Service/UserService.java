package com.example.User.Service;

import com.example.User.Model.Account;
import com.example.User.Model.Card;
import com.example.User.Model.User;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface UserService {
    //Page<User> findAll(Pageable pageable);

    User saveOrUpdateStudent(User user);

   Account SaveAccount(Account account);

   Card SaveCard(Card card);

    public User getUserById(String id);

    public Account getAccountById(ObjectId id);











}
