package com.example.User.Repository;

import com.example.User.Model.Card.Card;
import com.example.User.Model.Card.PhysicalCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhysicalCardRepository extends MongoRepository<PhysicalCard, String> {
    Page<PhysicalCard> findAll(Pageable pegeable);

}
