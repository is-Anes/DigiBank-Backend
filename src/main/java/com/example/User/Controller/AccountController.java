package com.example.User.Controller;
import com.example.User.Model.Account;
import com.example.User.Model.Branch;
import com.example.User.Model.Card.PhysicalCard;
import com.example.User.Model.Card.VirtualCard;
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

@CrossOrigin
@ApiOperation(value ="/api/account", tags = "Account Controller ")
@Validated
@RestController
@RequestMapping("/api/account")
public class AccountController {
    // AUTO WIRED START HERE
    @Autowired
    private UserRepository userRepository;

    private UserRestController userRestController;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserService userService;

    Random rn = new Random();
    int accountNumber = rn.nextInt(99999999) + 1;
    int cardNumber = rn.nextInt(99999999) + 1;
    int cvv = rn.nextInt(999) + 1;

    //////////////////////////////////////////////////////////////////////////////////////////////////



   //  LIST ALL Accounts
 //  @PreAuthorize("hasAuthority('ADMIN')")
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
   // @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Add an Account", response = Account.class)
    @PostMapping(value ="/save/{id}")
    public ResponseEntity<?> saveAccount( @RequestBody Account account, @PathVariable(value = "id") String id) {

        Map<String, Object> response = new HashMap<>();
        try{
            account.setAccountNumber((accountNumber));
            account.setCard(new ArrayList());
            User UserToUpdate = userService.getUserById(id);
            account.setUser(UserToUpdate.getId());
            accountRepository.save(account);
            UserToUpdate.setAcountVerified(true);
            userRepository.save(UserToUpdate);
            return new ResponseEntity<>(account, HttpStatus.OK);
        }catch (ConstraintViolationException e){
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////



    // Get Account By ID //

    @ApiOperation(value = "Get An Account By ID", response = Account.class)
    @GetMapping(value = "getAccount/{id}")
    public ResponseEntity<Account> getAccountBiId(@PathVariable(value = "id") String id){
        Account Accountdata = userService.getAccountById(id);
        return new ResponseEntity<>(Accountdata, HttpStatus.OK);
    }


    // Get Account By USER //
    @ApiOperation(value = "Get An Account By User ID", response = Account.class)
    @GetMapping(value = "getAccountByUser/{user}")
    public ResponseEntity<User> getAccountByUser(@PathVariable(value = "user") String user){
        Account AccountData = userService.getAccountByUser(user);
        Branch branch = userService.getBranchByName("Biat");
        Map<String, Object> response = new HashMap<>();
        response.put("ID", AccountData.getId());
        response.put("IBAN", AccountData.getAccountNumber());
        response.put("Balance",AccountData.getBalance());
        response.put("Bank",branch.getBank());
        response.put("Branch",branch.getAddress());
        response.put("Cards", AccountData.getCard());
        return new ResponseEntity(response, HttpStatus.OK);
    }

    // Get Account By Pending USer //
    @ApiOperation(value = "Get An Account By User ID", response = Account.class)
    @GetMapping(value = "getAccountByPendingUser")
    public ResponseEntity<Map<String, Object>> getAccountByPendingUser(){
        List<User>  PendingUser = (List<User>) userService.getAccountByPendingUser(false);

        return new ResponseEntity(PendingUser, HttpStatus.OK);
    }


    // Get Account By Active USer //
    @ApiOperation(value = "Get An Account By User ID", response = Account.class)
    @GetMapping(value = "getAccountByActiveUser")
    public ResponseEntity<Map<String, Object>> getAccountByActiveUser(){
        List<User>  PendingUser = (List<User>) userService.getAccountByPendingUser(true);

        return new ResponseEntity(PendingUser, HttpStatus.OK);
    }


    //add Virtual Card to Account

    @ApiOperation(value = "Add Virtual Card To Account", response = Account.class)
    @PostMapping(value = "AddVirtualCard/{id}")
    public ResponseEntity<Account> addVirtualCard(@RequestBody VirtualCard virtualCard, @PathVariable(value = "id") String id) {
        Account Accountdata = userService.getAccountById(id);
        ArrayList data = Accountdata.getCard();
        virtualCard.setId(data.size()+1);
        virtualCard.setType("Virtual");
        virtualCard.setCardNumber((cardNumber));
        virtualCard.setCvv(cvv);
        virtualCard.setCardPlan("Standard");
        virtualCard.setBalance(virtualCard.getBalance());
        virtualCard.setCardName(virtualCard.getCardName());
        virtualCard.setDateExp(virtualCard.getDateExp());
        data.add(virtualCard);
        Accountdata.setCard(data);
        accountRepository.save(Accountdata);
        Map<String, Object> response = new HashMap<>();
        response.put("card added: ", virtualCard);
        return new ResponseEntity<>(Accountdata, HttpStatus.OK);
    }

    //add Physical Card to Account

    @ApiOperation(value = "Add Virtual Card To Account", response = Account.class)
    @PostMapping(value = "AddPhysicalCard/{id}")
    public ResponseEntity<Account> addPhysicalCard(@RequestBody PhysicalCard physicalCard, @PathVariable(value = "id") String id) {
        Account Accountdata = userService.getAccountById(id);
        ArrayList data = Accountdata.getCard();
        physicalCard.setId(data.size()+1);
        physicalCard.setType("Physical");
        physicalCard.setStatus(physicalCard.getStatus());
        physicalCard.setCardNumber((cardNumber));
        physicalCard.setCvv(cvv);
        physicalCard.setCardPlan(physicalCard.getCardPlan());
        physicalCard.setBalance(Accountdata.getBalance());
        physicalCard.setDateExp(physicalCard.getDateExp());
        physicalCard.setAtm(physicalCard.isAtm());
        physicalCard.setTpe(physicalCard.isTpe());
        physicalCard.setDeliveryAddress(physicalCard.getDeliveryAddress());
        physicalCard.setDeliveryType(physicalCard.getDeliveryAddress());
        physicalCard.setOnlinePayment(physicalCard.isOnlinePayment());
        data.add(physicalCard);
        Accountdata.setCard(data);
        accountRepository.save(Accountdata);
        Map<String, Object> response = new HashMap<>();
        response.put("card added: ", physicalCard);
        return new ResponseEntity<>(Accountdata, HttpStatus.OK);
    }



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

    // Count all Users //
//    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Count All Accounts", response = User.class)
    @GetMapping(value = "/Count")
    public ResponseEntity<Map<String, Object>> Count() {
        Map<String, Object> response = new HashMap<>();
        response.put("Accounts",accountRepository.count() );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
