package com.example.User.Controller;
import com.example.User.Model.Account;
import com.example.User.Model.User;
import com.example.User.Repository.AccountRepository;
import com.example.User.Repository.UserRepository;
import com.example.User.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserService userService;

   //  LIST ALL Accounts
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllAccounts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size) {
        try {
            List<Account> accounts = new ArrayList<Account>();
            Pageable paging = PageRequest.of(page, size);
            Page<Account> pageTuts;
            pageTuts = accountRepository.findAll(paging);
            accounts = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("tutorials", accounts);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    // Add Account
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveAccount(@RequestBody Account account) {

        userService.SaveAccount(account);
        return new ResponseEntity("Account added successfully !", HttpStatus.OK);
    }


    // Get Account By ID //
    @GetMapping(value = "getAccount/{id}")
    public ResponseEntity<Account> getAccountBiId(@PathVariable(value = "id") ObjectId id){
        Account Accountdata = userService.getAccountById(id);
        return new ResponseEntity<>(Accountdata, HttpStatus.OK);
    }


    // Update Account //
    @PatchMapping("/Update/{id}")
    public ResponseEntity<String> update(@RequestBody Account account, @PathVariable("id") ObjectId id){
        Optional<Account> dbAccount = accountRepository.findById(id);
        // Modify the values of the Ordonnance object retrieved from the database
        if(dbAccount.isPresent()){
            Account accountToEdit = dbAccount.get();
            accountToEdit.setAccountNumber(account.getAccountNumber());
            accountToEdit.setBalance(account.getBalance());
            this.accountRepository.save(accountToEdit);
            return ResponseEntity.ok("Account with ID " + account.getId() + " was successfully updated.");
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
