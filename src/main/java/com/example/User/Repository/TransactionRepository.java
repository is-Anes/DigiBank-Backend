package com.example.User.Repository;

import com.example.User.Model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends MongoRepository<Transaction, String> {

    Page<Transaction> findAll(Pageable pegeable);
    List<Transaction>  findBySenderAccountNumber(String senderAccountNumber);
    List<Transaction>  findByReceiverAccountNumber(String receiverAccountNumber);
}
