package com.example.User.Controller;


import com.example.User.Model.Transaction;
import com.example.User.Repository.TransactionRepository;
import com.example.User.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private UserService userService;

    // Add Transaction
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveCard(@RequestBody Transaction transaction) {
        userService.saveTransaction(transaction);
        return new ResponseEntity("Transaction added successfully !", HttpStatus.OK);
    }


    //  LIST ALL Transactions
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllCards(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        try {
            List<Transaction> transaction = new ArrayList<Transaction>();
            Pageable paging = PageRequest.of(page, size);
            Page<Transaction> pageTuts;
            pageTuts = transactionRepository.findAll(paging);
            transaction = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("tutorials", transaction);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
