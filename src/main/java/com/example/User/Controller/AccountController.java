package com.example.User.Controller;
import com.example.User.DAO.BeneficiariesDAO.BeneficiariesDAO;
import com.example.User.DAO.BeneficiariesDAO.BeneficiariesDetails;
import com.example.User.DAO.UpdateCardSettings;
import com.example.User.DAO.UpdateFreez;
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
    String accountNumber =  String.valueOf(rn.nextInt(99999999) + 1);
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
            account.setBeneficiaries(new ArrayList());
            User UserToUpdate = userService.getUserById(id);
            account.setUser(UserToUpdate.getId());
            account.setBalance(100);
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
      //  response.put("Cards", AccountData.getCard());
        return new ResponseEntity(response, HttpStatus.OK);
    }


    // Get Only Cards By account //
    @ApiOperation(value = "Get cards By account ID", response = Account.class)
    @GetMapping(value = "getCardsByAccount/{id}")
    public ResponseEntity<Account> getCardsByAccount(@PathVariable(value = "id") String id){
        Account Accountdata = userService.getAccountById(id);
        Map<String, Object> response = new HashMap<>();
         response.put("card", Accountdata.getCard());
        return new ResponseEntity(response, HttpStatus.OK);
    }

    // Remove Card //
    @ApiOperation(value = "Remove Card", response = Account.class)
    @DeleteMapping(value = "removeCard/{id}")
    public ResponseEntity<Account> removeCard(@PathVariable(value = "id") String id, @RequestParam(defaultValue = "1") int index){
        Account Accountdata = userService.getAccountById(id);
        Accountdata.getCard().remove(index);
        accountRepository.save(Accountdata);
        Map<String, Object> response = new HashMap<>();
        response.put("card", Accountdata.getCard());
        return new ResponseEntity(response, HttpStatus.OK);
    }

    // Get Account By Pending USer //
    @ApiOperation(value = "Get An Account By User ID", response = Account.class)
    @GetMapping(value = "getAccountByPendingUser")
    public ResponseEntity<Map<String, Object>> getAccountByPendingUser(){
        List<User>  PendingUser =  userService.getAccountByPendingUser(false);

        return new ResponseEntity(PendingUser, HttpStatus.OK);
    }






    // Get Account By Active USer //
    @ApiOperation(value = "Get An Account By User ID", response = Account.class)
    @GetMapping(value = "getAccountByActiveUser")
    public ResponseEntity<Map<String, Object>> getAccountByActiveUser(){
        List<User>  PendingUser = (List<User>) userService.getAccountByPendingUser(true);

        return new ResponseEntity(PendingUser, HttpStatus.OK);
    }

    // get Account by Account Number
    @ApiOperation(value = "Get An Account By Account Number", response = Account.class)
    @GetMapping(value = "getAccountByAccountNumber/{accountNumber}")
    public ResponseEntity<Account> getAccountByAccountNumber(@PathVariable(value = "accountNumber") String accountNumber ){
        Account accountFound = userService.getAccountByAccountNumber(accountNumber);
        Map<String, Object> response = new HashMap<>();
        response.put("id",accountFound.getId());
        response.put("accountNumber",accountFound.getAccountNumber());
        response.put("balance",accountFound.getBalance());
        response.put("branch",accountFound.getBranch());
        response.put("user",accountFound.getUser());
        response.put("card",accountFound.getCard());
        return new ResponseEntity(response, HttpStatus.OK);
    }

    // get beneficiaries by Account id
    @ApiOperation(value = "Get beneficiaries By Account Id", response = Account.class)
    @GetMapping(value = "getBeneficiariesByAccountId/{id}")
    public ResponseEntity<Map<String, Object>> getBeneficiariesByAccountId(@PathVariable(value = "id") String id ){

        List<BeneficiariesDAO> transactions = userService.listBeneficiaries(id);
        return new ResponseEntity(transactions, HttpStatus.OK);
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
        physicalCard.setColor(physicalCard.getColor());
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
    @ApiOperation(value = "Update An Account", response = Account.class)
    @PatchMapping("/Update/{id}")
    public ResponseEntity<String> update(@RequestBody Account account, @PathVariable("id") String id){
        Optional<Account> dbAccount = accountRepository.findById(id);
        // Modify the values of the object retrieved from the database
        if(dbAccount.isPresent()){
            Account accountToEdit = dbAccount.get();
            accountToEdit.setAccountNumber(account.getAccountNumber());
            accountToEdit.setBalance(account.getBalance());
            accountToEdit.setBeneficiaries(account.getBeneficiaries());
            this.accountRepository.save(accountToEdit);
            return ResponseEntity.ok("Account number: " + account.getAccountNumber() + " was successfully updated.");
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Update Account //
    @ApiOperation(value = "Update An Account Balance", response = Account.class)
    @PatchMapping("/UpdateBalance/{id}")
    public ResponseEntity<String> UpdateBalance(@RequestBody Account account, @PathVariable("id") String id){
        Optional<Account> dbAccount = accountRepository.findById(id);
        // Modify the values of the object retrieved from the database
        if(dbAccount.isPresent()){
            Account accountToEdit = dbAccount.get();
            accountToEdit.setBalance(account.getBalance());
            this.accountRepository.save(accountToEdit);
            return ResponseEntity.ok( account.getBalance() + " were added to account");
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    // freez card //
    @ApiOperation(value = "Update An Account", response = Account.class)
    @PostMapping("/freezCard/{id}")
    public ResponseEntity<String> freezCard(@RequestBody UpdateFreez updateFreez, @PathVariable("id") String id){
        Optional<Account> dbAccount = accountRepository.findById(id);
        // Modify the values of the object retrieved from the database
        if(dbAccount.isPresent()){
            Account accountToEdit = dbAccount.get();
            ArrayList cardToEdit = accountToEdit.getCard();
            System.out.println(cardToEdit);
            if(updateFreez.getType().equals("Physical")){
                System.out.println(cardToEdit);
                PhysicalCard p = (PhysicalCard) cardToEdit.get(updateFreez.getIndex());
                p.setStatus(updateFreez.getStatus());
                cardToEdit.set(updateFreez.getIndex(),p);
            }else {
                System.out.println(cardToEdit);
                VirtualCard c = (VirtualCard) cardToEdit.get(updateFreez.getIndex());
                c.setStatus(updateFreez.getStatus());
                cardToEdit.set(updateFreez.getIndex(),c);
            }

            this.accountRepository.save(accountToEdit);
            if(updateFreez.getStatus() == true){
                return ResponseEntity.ok("Card was successfully Unfrozen.");
            }
            else {
                return ResponseEntity.ok("Card was successfully frozen.");
            }
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }



    // update card ATM ONLINE PAYMENT TPE
    @ApiOperation(value = "Update An Account", response = Account.class)
    @PostMapping("/updateCardSettings/{id}")
    public ResponseEntity<String> updateCardSettings(@RequestBody UpdateCardSettings updateCardSettings, @PathVariable("id") String id){
        Optional<Account> dbAccount = accountRepository.findById(id);
        // Modify the values of the object retrieved from the database
        if(dbAccount.isPresent()){
            Account accountToEdit = dbAccount.get();
            ArrayList cardToEdit = accountToEdit.getCard();
            if(updateCardSettings.getType().equals("Physical")){
                PhysicalCard p = (PhysicalCard) cardToEdit.get(updateCardSettings.getIndex());
                p.setAtm(updateCardSettings.isAtm());
                p.setOnlinePayment(updateCardSettings.isOnlinePayment());
                p.setTpe(updateCardSettings.isTpe());
                cardToEdit.set(updateCardSettings.getIndex(),p);
            }else {
                VirtualCard c = (VirtualCard) cardToEdit.get(updateCardSettings.getIndex());
                c.setOnlinePayment(updateCardSettings.isOnlinePayment());
                cardToEdit.set(updateCardSettings.getIndex(),c);
            }

            this.accountRepository.save(accountToEdit);
                return ResponseEntity.ok("Card was successfully updated.");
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
