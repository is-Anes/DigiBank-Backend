package com.example.User.Controller.Card;
import com.example.User.Model.Card.Card;
import com.example.User.Model.Card.PhysicalCard;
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
import org.springframework.web.bind.annotation.*;

import java.util.*;

@ApiOperation(value ="/api/Pcard", tags = "Physical Card Controller ")
@RestController
@RequestMapping("/api/Pcard")
public class PhysicalCardController {
    // AUTO WIRED START HERE
    @Autowired
    private PhysicalCardRepository physicalCardRepository;
    @Autowired
    private UserService userService;


    //////////////////////////////////////////////////////////////////////////////////////////////////



    // Add CARD
    @PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Add A Physical Card", response = Card.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveCard(@RequestBody PhysicalCard card) {
        physicalCardRepository.save(card);
        return new ResponseEntity("Physical Card added successfully !", HttpStatus.OK);
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////



      //LIST ALL Cards
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Physical Cards", response = PhysicalCard.class)
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllCards(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        try {
            List<PhysicalCard> cards = new ArrayList<PhysicalCard>();
            Pageable paging = PageRequest.of(page, size);
            Page<PhysicalCard> pageTuts;
            pageTuts = physicalCardRepository.findAll(paging);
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

    // Edit Card Info
//    @PreAuthorize("hasAuthority('ADMIN')")
//    @ApiOperation(value = "Update card infos", response = Card.class)
//    @PatchMapping("/Update/{id}")
//    public ResponseEntity<String> updateCard(@RequestBody UpdateCardInfo updatedcard, @PathVariable("id") String id){
//        Optional<Card> dbCard = cardRepository.findById(id);
//        if(dbCard.isPresent()){
//            Card cardToEdit = dbCard.get();
//            System.out.println("l9ithaaaaa"+cardToEdit.getCardNumber());
//            cardToEdit.setStatus(updatedcard.getStatus());
//            cardToEdit.setAtm(updatedcard.getAtm());
//            cardToEdit.setTpe(updatedcard.getTpe());
//            cardToEdit.setOnlinePayment(updatedcard.getOnlinePayment());
//            this.cardRepository.save(cardToEdit);
//            System.out.println("EDITED CARD STATUS : "+cardToEdit.getStatus());
//            return ResponseEntity.ok("Card with ID " + cardToEdit.getId() + " was successfully updated.");
//        }
//        else {
//            return new ResponseEntity("Card does not exist !",HttpStatus.NOT_FOUND);
//        }
//    }

}
