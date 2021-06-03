package com.example.User.Controller.Card;

import com.example.User.Model.Account;
import com.example.User.Model.Card.VirtualCard;
import com.example.User.Repository.CardRepository;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@ApiOperation(value ="/api/cards", tags = "all Card Controller ")
@RestController
@Validated
@RequestMapping("/api/card")
public class CardsController {
    // AUTO WIRED START HERE

    @Autowired
    private UserService userService;
    @Autowired
    private  CardRepository cardRepository;

    Random rn = new Random();
    int cardNumber = rn.nextInt(99999999) + 1;

    Random rnn = new Random();
    int cvv = rnn.nextInt(999) + 1;

//
//    @ApiOperation(value = "Add Virtual Card To Account", response = Account.class)
//    @PostMapping(value = "AddVirtualCard/{id}")
//    public ResponseEntity<Account> addVirtualCard(@RequestBody VirtualCard virtualCard, @PathVariable(value = "id") String id) {
//        Account Accountdata = userService.getAccountById(id);
//        ArrayList data = Accountdata.getCard();
//        virtualCard.setType("Virtual");
//        virtualCard.setCardNumber((cardNumber));
//        virtualCard.setCvv(cvv);
//        virtualCard.setCardPlan("Standard");
//        cardRepository.save(virtualCard);
//        data.add(virtualCard);
//        Accountdata.setCard(data);
//        Map<String, Object> response = new HashMap<>();
//        response.put("card added: ", virtualCard);
//        return new ResponseEntity<>(Accountdata, HttpStatus.OK);
//    }



}
