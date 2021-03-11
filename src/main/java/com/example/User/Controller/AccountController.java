package com.example.User.Controller;
import com.example.User.Model.Account;
import com.example.User.Model.User;
import com.example.User.Repository.AccountRepository;
import com.example.User.Repository.UserRepository;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.ConstraintViolationException;
import java.util.*;

@ApiOperation(value ="/api/account", tags = "Account Controller ")
@Validated
@RestController
@RequestMapping("/api/account")
public class AccountController {
    // AUTO WIRED START HERE
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserService userService;
    //////////////////////////////////////////////////////////////////////////////////////////////////



   //  LIST ALL Accounts
   @PreAuthorize("hasAuthority('ADMIN')")
   @ApiOperation(value = "List All Accounts", response = Account.class)
   @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllAccounts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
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
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////


    // Add Account
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Add an Account", response = Account.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveAccount(@Validated @RequestBody Account account) {
        Map<String, Object> response = new HashMap<>();
        try{
            accountRepository.save(account);
            return new ResponseEntity<>("Account added successfully !", HttpStatus.OK);
        }catch (ConstraintViolationException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }

    }


    //////////////////////////////////////////////////////////////////////////////////////////////////



    // Get Account By ID //
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Get An Account By ID", response = Account.class)
    @GetMapping(value = "getAccount/{id}")
    public ResponseEntity<Account> getAccountBiId(@PathVariable(value = "id") String id){
        Account Accountdata = userService.getAccountById(id);
        return new ResponseEntity<>(Accountdata, HttpStatus.OK);
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////

    // Update Account //
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Update An Account", response = Account.class)
    @PatchMapping("/Update/{id}")
    public ResponseEntity<String> update(@RequestBody Account account, @PathVariable("id") String id){
        Optional<Account> dbAccount = accountRepository.findById(id);
        // Modify the values of the Ordonnance object retrieved from the database
        if(dbAccount.isPresent()){
            Account accountToEdit = dbAccount.get();
            accountToEdit.setAccountNumber(account.getAccountNumber());
            accountToEdit.setBalance(account.getBalance());
            this.accountRepository.save(accountToEdit);
            return ResponseEntity.ok("Account number :  " + account.getAccountNumber() + " was successfully updated.");
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
