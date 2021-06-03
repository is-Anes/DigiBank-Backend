package com.example.User.Controller;

import com.example.User.Model.Account;
import com.example.User.Model.Bank;
import com.example.User.Model.User;
import com.example.User.Repository.BankRepository;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApiOperation(value ="/api/bank", tags = "bank Controller ")
@RestController
@Validated
@RequestMapping("/api/bank")
public class BankController {
    @Autowired
    private UserService userService;

    @Autowired
    private BankRepository bankRepository;


    //////////////////////////////////////////////////////////////////////////////////////////////////


    // Add Bank
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Add A bank", response = Bank.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveBank(@RequestBody Bank bank) {
        userService.saveBank(bank);
        return new ResponseEntity("Bank added successfully !", HttpStatus.OK);
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////



    //  LIST ALL Banks
@PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Banks", response = Bank.class)
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllCards(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        try {
            List<Bank> Bank = new ArrayList<Bank>();
            Pageable paging = PageRequest.of(page, size);
            Page<Bank> pageTuts;
            pageTuts = bankRepository.findAll(paging);
            Bank = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("Banks: ", Bank);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////
}


