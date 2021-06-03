package com.example.User.Controller;
import com.example.User.Model.Account;
import com.example.User.Model.Branch;
import com.example.User.Model.User;
import com.example.User.Repository.BranchRepository;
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

@ApiOperation(value ="/api/branch", tags = "Branch Controller ")
@RestController
@Validated
@RequestMapping("/api/branch")
public class BranchController {
    @Autowired
    private UserService userService;

    @Autowired
    private BranchRepository branchRepository;

    //////////////////////////////////////////////////////////////////////////////////////////////////



    // Add Branch
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Add A Branch", response = Branch.class)
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveBranch(@RequestBody Branch branch) {
        userService.saveBranch(branch);
        return new ResponseEntity("Branch added successfully \n Address:  "+branch.getAddress()+", belongs to Bank " +
                branch.getBank()+"\n Opens at : "+branch.getOpenAt()+"\n Closes At : "+branch.getCloseAt(), HttpStatus.OK);
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////



    //  LIST ALL Branchs
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Branchs", response = Branch.class)
    @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllBranches(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        try {
            List<Branch> branch = new ArrayList<Branch>();
            Pageable paging = PageRequest.of(page, size);
            Page<Branch> pageTuts;
            pageTuts = branchRepository.findAll(paging);
            branch = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("Branches: ", branch);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    // Get Branch By ID //
    @ApiOperation(value = "Get Branch By ID", response = Branch.class)
    @GetMapping(value = "getBranchByID/{id}")
    public ResponseEntity<User> getBranchByID(@PathVariable(value = "id") String id){
        Optional<Branch> branchData = branchRepository.findById(id);
        if(branchData.isPresent())
        {
          Branch BranchFound =  branchData.get();
            Map<String, Object> response = new HashMap<>();
            response.put("ID", BranchFound.getId());
            response.put("Address", BranchFound.getAddress());
            response.put("Opens At",BranchFound.getOpenAt());
            response.put("Closes At",BranchFound.getCloseAt());
            return new ResponseEntity(response, HttpStatus.OK);
        }
        else{
            return new ResponseEntity("No Branch with Inserted ID Found ", HttpStatus.OK);
        }
    }

}
