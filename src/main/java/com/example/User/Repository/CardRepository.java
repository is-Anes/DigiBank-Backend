package com.example.User.Repository;

import com.example.User.Model.Account;
import com.example.User.Model.Card;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CardRepository extends MongoRepository<Card, String> {
    Page<Card> findAll(Pageable pegeable);

}
