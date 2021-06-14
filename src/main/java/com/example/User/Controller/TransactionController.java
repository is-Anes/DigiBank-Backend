package com.example.User.Controller;
import com.example.User.DAO.TransactionDAO.TransactionDAO;
import com.example.User.Model.Account;
import com.example.User.Model.Transaction;
import com.example.User.Repository.TransactionRepository;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.ConstraintViolationException;
import java.util.*;

@CrossOrigin
@ApiOperation(value ="/api/transaction", tags = "Transactions Controller ")
@RestController
@Validated
@RequestMapping("/api/transaction")
public class TransactionController {
    // AUTO WIRED START HERE
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private AccountController accountController;
    //////////////////////////////////////////////////////////////////////////////////////////////////


    // Add Transaction
  //  @PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Add a Transaction", response = Transaction.class)
    @PostMapping(value ="/save")
    public ResponseEntity<Transaction> saveTransaction(@RequestBody Transaction transaction ) {
        try {
        // getting the receiver account
        Account receiver = userService.getAccountByAccountNumber(transaction.getReceiverAccountNumber());
        // getting the sender account
        Account sender = userService.getAccountByAccountNumber(transaction.getSenderAccountNumber());
        // setting the sender account number
        transaction.setSenderAccountNumber(sender.getId());
        // setting the amount to be transferred
        transaction.setAmountSent(transaction.getAmountSent());
        // setting the receiver account number
        transaction.setReceiverAccountNumber(receiver.getId());
        // Testing if amount sent < balance
        if (sender.getBalance() <= transaction.getAmountSent()){
            Map<String, Object> response = new HashMap<>();
            response.put("Response","insufficient funds");
            return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
        }else{
            // retrieving money from the sender balance
            sender.setBalance(sender.getBalance() - transaction.getAmountSent());
            // adding money to the receiver balance
            receiver.setBalance(receiver.getBalance() + transaction.getAmountSent() );
            // Adding beneficiary to sender list
            ArrayList SenderBeneficiaries = sender.getBeneficiaries();
            SenderBeneficiaries.add(receiver.getId());
            sender.setBeneficiaries(SenderBeneficiaries);
            // updating the sender account with the new balance
            accountController.update(sender,sender.getId());
            // updating the receiver account with the new balance
            accountController.update(receiver,receiver.getId());
            transaction.setCreatedAt(new Date());
            // saving the transaction
            userService.saveTransaction(transaction);
            Map<String, Object> response = new HashMap<>();
            response.put("Response","Transaction Completed");
            return new ResponseEntity(response, HttpStatus.OK);
        }
        } catch (ConstraintViolationException e) {
            return new ResponseEntity(e.getConstraintViolations(), HttpStatus.BAD_REQUEST);
        }
    }


    // get transaction by account
    @ApiOperation(value = "Get Transaction By Account ", response = Transaction.class)
    @GetMapping(value = "getTransactionByAccountNumber/{senderAccountNumber}")
    public ResponseEntity<Map<String, Object>> getTransactionByAccount(@PathVariable(value = "senderAccountNumber") String accountNumber ){
        List<TransactionDAO> users = userService.queryTransactions(accountNumber);
        return new ResponseEntity(users, HttpStatus.OK);
    }



    //  LIST ALL Transactions
    //@PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Transactions", response = Transaction.class)
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllCards(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        try {
            List<Transaction> transaction = new ArrayList<Transaction>();
            Pageable paging = PageRequest.of(page, size);
            Page<Transaction> pageTuts;
            pageTuts = transactionRepository.findAll(paging);
            transaction = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("Transactions", transaction);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
