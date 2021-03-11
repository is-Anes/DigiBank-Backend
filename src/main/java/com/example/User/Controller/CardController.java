package com.example.User.Controller;
import com.example.User.Model.Account;
import com.example.User.Model.Card;
import com.example.User.Model.User;
import com.example.User.Repository.CardRepository;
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
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApiOperation(value ="/api/card", tags = "Card Controller ")
@RestController
@RequestMapping("/api/card")
public class CardController {
    // AUTO WIRED START HERE
    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private UserService userService;


    //////////////////////////////////////////////////////////////////////////////////////////////////



    // Add CARD
    @PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Add A Card", response = Card.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveCard(@RequestBody Card card) {
        userService.SaveCard(card);
        return new ResponseEntity("Card added successfully !", HttpStatus.OK);
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////



    //  LIST ALL Cards
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Cards", response = Card.class)
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllCards(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        try {
            List<Card> cards = new ArrayList<Card>();
            Pageable paging = PageRequest.of(page, size);
            Page<Card> pageTuts;
            pageTuts = cardRepository.findAll(paging);
            cards = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("tutorials", cards);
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
