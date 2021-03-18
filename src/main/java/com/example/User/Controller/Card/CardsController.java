package com.example.User.Controller.Card;

import com.example.User.Model.Card.Card;
import com.example.User.Model.Card.CardVirtual;
import com.example.User.Model.Card.PhysicalCard;
import com.example.User.Repository.CardRepository;
import com.example.User.Repository.PhysicalCardRepository;
import com.example.User.Repository.VCardRepository;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApiOperation(value ="/api/cards", tags = "all Card Controller ")
@RestController
@RequestMapping("/api/card")
public class CardsController {
    // AUTO WIRED START HERE
    @Autowired
    private PhysicalCardRepository PhysicalCardRepository;
    @Autowired
    private VCardRepository vCardRepository;
    @Autowired
    private UserService userService;




////List All Physical Cards
//    @PreAuthorize("hasAnyAuthority('ADMIN')")
//    @ApiOperation(value = "List All Physical Cards", response = PhysicalCard.class)
//    @GetMapping(value ="/list")
//    public ResponseEntity<Map<String, Object>> GetAllCards(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
//        try {
//            List<PhysicalCard> cards = new ArrayList<PhysicalCard>();
//            Pageable paging = PageRequest.of(page, size);
//            Page<PhysicalCard> pageTuts;
//            pageTuts = PhysicalCardRepository.findAll(paging);
//            cards = pageTuts.getContent();
//            Map<String, Object> response = new HashMap<>();
//            response.put("Physical Cards Available : ", cards);
//            response.put("currentPage", pageTuts.getNumber());
//            response.put("totalItems", pageTuts.getTotalElements());
//            response.put("totalPages", pageTuts.getTotalPages());
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//
//    //List All Physical Cards
//    @PreAuthorize("hasAnyAuthority('ADMIN')")
//    @ApiOperation(value = "List All Physical Cards", response = PhysicalCard.class)
//    @GetMapping(value ="/list")
//    public ResponseEntity<Map<String, Object>> GetAllVirtualCards(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
//        try {
//            List<CardVirtual> cards = new ArrayList<CardVirtual>();
//            Pageable paging = PageRequest.of(page, size);
//            Page<CardVirtual> pageTuts;
//            pageTuts = vCardRepository.findAll(paging);
//            cards = pageTuts.getContent();
//            Map<String, Object> response = new HashMap<>();
//            response.put("Physical Cards Available : ", cards);
//            response.put("currentPage", pageTuts.getNumber());
//            response.put("totalItems", pageTuts.getTotalElements());
//            response.put("totalPages", pageTuts.getTotalPages());
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//

}
