package com.example.User.Service;

import com.example.User.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface UserService {
    //Page<User> findAll(Pageable pageable);

    User saveOrUpdateStudent(User user);

    public User getUserById(String id);








}
