package com.example.User.Repository;

import com.example.User.Model.Branch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BranchRepository extends MongoRepository<Branch, String> {
    Page<Branch> findAll(Pageable pegeable);

    Branch findBybank(String bank);
}
