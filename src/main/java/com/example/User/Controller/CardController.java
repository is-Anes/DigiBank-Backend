package com.example.User.Controller;

import com.example.User.Model.Account;
import com.example.User.Model.Card;
import com.example.User.Repository.CardRepository;
import com.example.User.Repository.UserRepository;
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
@RequestMapping("/api/card")
public class CardController {
    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private UserService userService;

    // Add Account
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveCard(@RequestBody Card card) {
        userService.SaveCard(card);
        return new ResponseEntity("Card added successfully !", HttpStatus.OK);
    }


    //  LIST ALL Cards
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllCards(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size) {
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


}
