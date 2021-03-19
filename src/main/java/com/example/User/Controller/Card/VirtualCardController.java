package com.example.User.Controller.Card;

import com.example.User.Controller.UserRestController;
import com.example.User.DAO.CardDAO.UpdateCardInfo;
import com.example.User.Model.Card.CardVirtual;
import com.example.User.Repository.VCardRepository;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@ApiOperation(value ="/api/Vcard", tags = "Virtual Card Controller ")
@RestController
@Validated
@RequestMapping("/api/Vcard")
public class VirtualCardController {
    // AUTO WIRED START HERE
    @Autowired
    private VCardRepository VirtualCardRepository;






    // Add CARD
    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    @ApiOperation(value = "Add A Virtual Card", response = CardVirtual.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveVCard(@RequestBody CardVirtual Vcard) {
        VirtualCardRepository.save(Vcard);
        return new ResponseEntity("Virtual Card added successfully !", HttpStatus.OK);
    }



   //  Freez or Unfreez Card
   @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    @ApiOperation(value = "Update card infos", response = CardVirtual.class)
    @PatchMapping("/UpdateStatus/{id}")
    public ResponseEntity<String> updateCard(@RequestBody UpdateCardInfo updatedcard, @PathVariable("id") String id){
        Optional<CardVirtual> dbCard = VirtualCardRepository.findById(id);
        if(dbCard.isPresent()){
            CardVirtual cardToEdit = dbCard.get();
            cardToEdit.setStatus(updatedcard.getStatus());
            this.VirtualCardRepository.save(cardToEdit);
            return ResponseEntity.ok("Virtual Card with ID " + cardToEdit.getId() + " was successfully Freezed or unfreezed.");
        }
        else {
            return new ResponseEntity("Card does not exist !",HttpStatus.NOT_FOUND);
        }
    }


}
