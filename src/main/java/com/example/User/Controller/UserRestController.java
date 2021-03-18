package com.example.User.Controller;
import com.example.User.DAO.UpdateAvatar;
import com.example.User.DAO.UpdateUserInfoDAO;
import com.example.User.DAO.UserPasswordDAO;
import com.example.User.Model.User;
import com.example.User.Repository.UserRepository;
import com.example.User.Service.FilesStorageService;
import com.example.User.Service.FilesStorageServiceImpl;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.validation.ConstraintViolationException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@ApiOperation(value ="/api/user", tags = "Users Controller")
@RestController
@Validated
@RequestMapping("/api/user")
public class UserRestController {
    // AUTO WIRED START HERE
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FilesStorageService storageService;
    @Autowired
    private FilesStorageServiceImpl filesStorageServiceImpl;
    // Password Encoder
    @Autowired
    private PasswordEncoder passwordEncoder;






    // LIST ALL USERS
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Users", response = User.class)
   @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestHeader("Authorization") String token) {
       try {
           System.out.println(token);
            List<User> user = new ArrayList<User>();
            Pageable paging = PageRequest.of(page, size);
            Page<User> pageTuts;
            pageTuts = userRepository.findAll(paging);
            user = pageTuts.getContent();
          Map<String, Object> response = new HashMap<>();
            response.put("User Detail", user);
            response.put("currentPage", pageTuts.getNumber());
            response.put("totalItems", pageTuts.getTotalElements());
            response.put("totalPages", pageTuts.getTotalPages());
           return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (ConstraintViolationException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }







    // Add User
    @ApiOperation(value = "Register a user", response = User.class)
    @PostMapping(value ="/save")
    public ResponseEntity<Map<String, Object>> saveUser( @RequestBody User user ) {
        Map<String, Object> response = new HashMap<>();

            if(user.getPassword().length()<8){
                return new ResponseEntity("Password too Short, For Security reasons, Password must have a minimum of \n" +
                        "- 8 characters \n" +
                        "- Upper case \n- numbers \n- special characters", HttpStatus.BAD_REQUEST);
            }else{
                try {
                    Pattern p = Pattern.compile("[^A-Za-z0-9]");
                    Matcher m = p.matcher(user.getPassword());
                    boolean b = m.find();
                    if (b) {
                        try{

                            user.setPassword(passwordEncoder.encode(user.getPassword()));
                            User userAdded = userRepository.save(user);
                            return new ResponseEntity("User " + user.getFirstName() + " Registered with id: " + userAdded.getId() + " Password " +
                                    "encoded successfully", HttpStatus.OK);
                        }catch (ConstraintViolationException e){
                            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
                        }
                    }else{
                        return new ResponseEntity("Password Must Contain :\n" +
                                "* Upper case(s)\n* Number(s)\n* Special Character(s)", HttpStatus.BAD_REQUEST);
                    }
                } catch (ConstraintViolationException e) {
                    return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
                }
            }


    }





    // Get User By ID //
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Get User By ID", response = User.class)
    @GetMapping(value = "getUser/{id}")
    public ResponseEntity<User> getUserBiId(@PathVariable(value = "id") String id){
        User userData = userService.getUserById(id);
            return new ResponseEntity<>(userData, HttpStatus.OK);
    }





    // Update Password
    @PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Update User Password", response = User.class)
    @PatchMapping("/updatePassword/{id}")
    public ResponseEntity<String> updatePassword(@RequestBody UserPasswordDAO user, @PathVariable("id") String id){
        Optional<User> dbUser = userRepository.findById(id);
        if(dbUser.isPresent()){
            String oldPasswordDB = dbUser.get().getPassword();
            String oldPassword = user.getOldPassword();
           if( passwordEncoder.matches(user.getOldPassword(),oldPasswordDB) && user.getNewPassword().equals(user.getConfirmNewPassword()) ){
               User userToEdit = dbUser.get();
               Pattern p = Pattern.compile("[^A-Za-z0-9]");
               Matcher m = p.matcher(user.getNewPassword());
               boolean b = m.find();
               if (b) {
                   userToEdit.setPassword(passwordEncoder.encode(user.getNewPassword()));
                   this.userRepository.save(userToEdit);
               }else{
                   return new ResponseEntity("Operation Failed, For Security reasons, Password must have a minimum of \n" +
                           "- 8 characters \n" +
                           "- Upper case \n- numbers \n- special characters", HttpStatus.BAD_REQUEST);
                    }


           }else{
               return new ResponseEntity("Operation Failed, Old and new passwords does not match !", HttpStatus.BAD_REQUEST);
           }
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok("Password Updated Successfully");

    }





    // Delete User By Id//
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "delete User By ID", response = User.class)
    @DeleteMapping("/Remove/{id}")
    public ResponseEntity deleteUser(@PathVariable String id) throws Exception {
        userRepository.deleteById(id);
        HashMap<String,String> resp = new HashMap<>();
        resp.put("message", "User with id : "+id+" is successfully deleted");
        return new ResponseEntity<>(resp, HttpStatus.OK);
    }





    // Delete All Users //
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Delete All Users", response = User.class)
    @DeleteMapping("/RemoveAll")
    public ResponseEntity deleteAllUsers() throws Exception {
        userRepository.deleteAll();
        HashMap<String,String> resp = new HashMap<>();
        resp.put("message", "All Users Deleted Successfully !");
        return new ResponseEntity<>(resp, HttpStatus.OK);
    }





    // Update User
   @PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Update User By ID", response = User.class)
    @PatchMapping("/Update/{id}")
    public ResponseEntity<String> update(@RequestBody UpdateUserInfoDAO updatedUser, @PathVariable("id") String id){
        Optional<User> dbUser = userRepository.findById(id);
        // Modify the values of the Ordnance object retrieved from the database
        if(dbUser.isPresent()){
            User userToEdit = dbUser.get();
            userToEdit.setEmail(updatedUser.getEmail());
            userToEdit.setAddress(updatedUser.getAddress());
            this.userRepository.save(userToEdit);
            return ResponseEntity.ok("User with ID " + userToEdit.getId() + " was successfully updated.");
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }





    // upload avatar
    @PostMapping("/uploadPhoto")
    public ResponseEntity uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            if(file.getContentType().equals("image/jpeg") || file.getContentType().equals("image/png"))
            {
                System.out.println("TYPEEE : "+file.getContentType());
                storageService.save(file);
                System.out.println("File : "+file);
                return new ResponseEntity("File Uploaded Successfully To : "+filesStorageServiceImpl.root,HttpStatus.OK);
            } else
                return new ResponseEntity("Please verify the image type ! ",HttpStatus.EXPECTATION_FAILED);
        } catch (Exception e) {
            return new ResponseEntity("Could not upload the file: " + file.getOriginalFilename() + "!"
                    ,HttpStatus.EXPECTATION_FAILED);
        }
    }


    // Count all Users //
    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Count All Users", response = User.class)
    @GetMapping(value = "/Count")
    public ResponseEntity<Map<String, Object>> Count() {
        Map<String, Object> response = new HashMap<>();
        response.put("Users",userRepository.count() );
         return new ResponseEntity<>(response, HttpStatus.OK);
    }







}
