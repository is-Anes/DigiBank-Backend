package com.example.User.Controller.Card;

import com.example.User.Controller.UserRestController;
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


}
