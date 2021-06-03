package com.example.User.Repository;

import com.example.User.Model.Card.VirtualCard;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CardRepository extends MongoRepository<VirtualCard,String> {

}
