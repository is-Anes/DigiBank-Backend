package com.example.User.Repository;

import com.example.User.Model.Card.Card;
import com.example.User.Model.Card.CardVirtual;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VCardRepository extends MongoRepository<CardVirtual, String> {
    Page<CardVirtual> findAll(Pageable pegeable);
}
