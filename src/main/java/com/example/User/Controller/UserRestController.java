package com.example.User.Controller;
import com.example.User.Model.User;
import com.example.User.Repository.UserRepository;
import com.example.User.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/user")
public class UserRestController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;



    // LIST ALL USERS
   @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
       try {
            List<User> user = new ArrayList<User>();
            Pageable paging = PageRequest.of(page, size);
            Page<User> pageTuts;
            pageTuts = userRepository.findAll(paging);
            user = pageTuts.getContent();
            Map<String, Object> response = new HashMap<>();
            response.put("tutorials", user);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
           System.out.println("ahahahahahahahahha");
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }




    // Add User
    @PostMapping(value ="/save")
    public ResponseEntity<?> saveUser( @RequestBody User user) {
        userService.saveOrUpdateStudent(user);
      return new ResponseEntity("User added successfully, Details :"+"\n"+user.getFirstName()+"\n"+user.getNationality()+"\n"
              +user.getCin()+"\n"+user.getAddress()+"\n"+"User ID : "+user.getId(), HttpStatus.OK);
    }




    // Get User By ID //
    @GetMapping(value = "getUser/{id}")
    public ResponseEntity<User> getUserBiId(@PathVariable(value = "id") String id){
        User userData = userService.getUserById(id);
            return new ResponseEntity<>(userData, HttpStatus.OK);
    }



    // Delete User By Id//
    @DeleteMapping("/Remove/{id}")
    public ResponseEntity deleteUser(@PathVariable String id) throws Exception {
        userRepository.deleteById(id);
        HashMap<String,String> resp = new HashMap<>();
        resp.put("message", "User with id : "+id+" is successfully deleted");
        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    // Delete All Users //
    @DeleteMapping("/RemoveAll")
    public ResponseEntity deleteAllUsers() throws Exception {
        userRepository.deleteAll();
        HashMap<String,String> resp = new HashMap<>();
        resp.put("message", "All Users Deleted Successfully !");
        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    // Update User //
    @PatchMapping("/Update/{id}")
    public ResponseEntity<String> update(@RequestBody User user, @PathVariable("id") String id){
        Optional<User> dbUser = userRepository.findById(id);
        // Modify the values of the Ordonnance object retrieved from the database
        if(dbUser.isPresent()){
            User userToEdit = dbUser.get();
            userToEdit.setFirstName(user.getFirstName());
            userToEdit.setLastName(user.getLastName());
            userToEdit.setAddress(user.getAddress());
            this.userRepository.save(userToEdit);
            return ResponseEntity.ok("User with ID " + user.getId() + " was successfully updated.");
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Count all Users //
    @GetMapping(value = "/Count")
    public ResponseEntity<Map<String, Object>> Count() {
        Map<String, Object> response = new HashMap<>();
        response.put("Users",userRepository.count() );
         return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
