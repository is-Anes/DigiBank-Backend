package com.example.User.Controller.Card;
import com.example.User.DAO.CardDAO.UpdateCardInfo;
import com.example.User.Model.Card.Card;
import com.example.User.Model.Card.PhysicalCard;
import com.example.User.Repository.CardRepository;
import com.example.User.Repository.PhysicalCardRepository;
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

import java.util.*;

@ApiOperation(value ="/api/Pcard", tags = "Physical Card Controller ")
@RestController
@Validated
@RequestMapping("/api/Pcard")
public class PhysicalCardController {
    // AUTO WIRED START HERE
    @Autowired
    private PhysicalCardRepository physicalCardRepository;
    @Autowired
    private UserService userService;







    // Add CARD
    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    @ApiOperation(value = "Add A Physical Card", response = Card.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveCard(@RequestBody PhysicalCard card) {
        physicalCardRepository.save(card);
        return new ResponseEntity("Physical Card added successfully !", HttpStatus.OK);
    }





}
