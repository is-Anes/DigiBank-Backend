package com.example.User.Repository;

import com.example.User.Model.Card.Card;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CardRepository extends MongoRepository<Card,String> {

}
