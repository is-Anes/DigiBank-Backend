package com.example.User.Repository;
import com.example.User.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String>{
    Page<User> findAll(Pageable pegeable);

    User findByphoneNumber(String phoneNumber);
    List<User> findByacountVerified(boolean acountVerified);
    boolean existsByPhoneNumber(String phoneNumber);

}
