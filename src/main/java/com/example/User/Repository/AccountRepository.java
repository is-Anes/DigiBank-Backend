package com.example.User.Repository;

import com.example.User.Model.Account;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface AccountRepository extends MongoRepository<Account, String> {
    Page<Account> findAll(Pageable pegeable);

    Account findByUser(String user);

    Account findByaccountNumber(String accountNumber);
}
