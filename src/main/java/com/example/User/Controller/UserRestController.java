package com.example.User.Controller;
import com.example.User.DAO.*;
import com.example.User.Model.Account;
import com.example.User.Model.User;
import com.example.User.Repository.UserRepository;
import com.example.User.Service.FilesStorageService;
import com.example.User.Service.FilesStorageServiceImpl;
import com.example.User.Service.UserService;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.validation.ConstraintViolationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@CrossOrigin
@ApiOperation(value ="/api/user", tags = "Users Controller")
@RestController
@Validated
@RequestMapping("/api/user")
public class UserRestController {

    // AUTO WIRED START HERE
    @Autowired
    private UserService userService;
    @Autowired
    private AccountController accountController;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FilesStorageService storageService;
    @Autowired
    private FilesStorageServiceImpl filesStorageServiceImpl;
    // Password Encoder
    @Autowired
    private PasswordEncoder passwordEncoder;
    public static String uploadDirectory = System.getProperty("user.dir")+"/uploads";





    // LIST ALL USERS
   // @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "List All Users", response = User.class)
   @GetMapping(value ="/list")
    public ResponseEntity<Map<String, Object>> GetAllUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
       try {
            List<User> user = new ArrayList<User>();
            Pageable paging = PageRequest.of(page, size);
            Page<User> pageTuts;
            pageTuts = userRepository.findAll(paging);
            user = pageTuts.getContent();
          Map<String, Object> response = new HashMap<>();
            response.put("UserDetail", user);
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
    @RequestMapping(value ="/save", method = RequestMethod.POST, consumes = { "multipart/form-data" })
    public ResponseEntity<Map<String, Object>> Register(@ModelAttribute KYCPhotos kycPhotos) {
            if(kycPhotos.getCodePIN().length() == 4 ){

                User user = new User();
                try {
                    Pattern p = Pattern.compile("[0-9]");
                    Matcher m = p.matcher(kycPhotos.getCodePIN());
                    boolean b = m.find();
                    if (b) {
                        try{

                            user.setCodePIN(passwordEncoder.encode(kycPhotos.getCodePIN()));
                            user.setCreatedAt(new Date());
                            user.setFirstName(kycPhotos.getFirstName());
                            user.setLastName(kycPhotos.getLastName());
                            user.setAddress(kycPhotos.getAddress());
                            user.setEmail(kycPhotos.getEmail());
                            user.setCin(kycPhotos.getCin());
                            user.setNationality(kycPhotos.getNationality());
                            user.setPhoneNumber(kycPhotos.getPhoneNumber());
                            user.setAcountVerified(kycPhotos.isAcountVerified());
                            user.setMailVerified(kycPhotos.isMailVerified());
                            user.setPhoneVerified(kycPhotos.isPhoneVerified());
                            user.setRoles(kycPhotos.getRoles());
                            //save
                            User userAdded = userRepository.save(user);

                            StringBuilder fileNames = new StringBuilder();
                            String uploadDir = "/Users/macbookpro/Downloads/Developer/Uploads/"+userAdded.getId()+"/";
                            String frontID = "frontID";
                            String backID = "backID";
                            String facePhoto = "facePhoto";
                            if(kycPhotos.getFiles() != null){
                                for (MultipartFile file : kycPhotos.getFiles()) {
                                    fileNames.append(file.getOriginalFilename()+" ");
                                    try {
                                        if(!Files.isDirectory(Paths.get("/Users/macbookpro/Downloads/Developer/Uploads/"+userAdded.getId()+"/"))){
                                            Files.createDirectory(Path.of("/Users/macbookpro/Downloads/Developer/Uploads/"+userAdded.getId()+"/"));
                                        }
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                }

                                storageService.save(kycPhotos.getFiles()[0],uploadDir,frontID);
                                storageService.save(kycPhotos.getFiles()[1],uploadDir,backID);
                                storageService.save(kycPhotos.getFiles()[2],uploadDir,facePhoto);

                                user.setFrontID(uploadDir+frontID+"."+FilenameUtils.getExtension(kycPhotos.getFiles()[0].getOriginalFilename()));
                                user.setBackID(uploadDir+backID+"."+FilenameUtils.getExtension(kycPhotos.getFiles()[1].getOriginalFilename()));
                                user.setFacePhoto(uploadDir+facePhoto+"."+FilenameUtils.getExtension(kycPhotos.getFiles()[2].getOriginalFilename()));

                            }
                            //update user photo
                            User userUpdated = userRepository.save(user);

                            Map<String, Object> response = new HashMap<>();
                            response.put("id",userUpdated.getId());
                            response.put("firstName", userUpdated.getFirstName());
                            response.put("lastName",userUpdated.getLastName());
                            response.put("nationality",userUpdated.getNationality());
                            response.put("phoneNumber", userUpdated.getPhoneNumber());
                            response.put("address", userUpdated.getAddress());
                            response.put("roles",userUpdated.getRoles());
                            response.put("email",userUpdated.getEmail());
                            response.put("cin", userUpdated.getCin());
                            response.put("phoneVerified", userUpdated.isPhoneVerified());
                            response.put("mailVerified",userUpdated.isMailVerified());
                            response.put("acountVerified",userUpdated.isAcountVerified());
                            response.put("avatar", userUpdated.getAvatar());
                            response.put("birthDate",userUpdated.getBirthDate());
                            response.put("CreatedAt",userUpdated.getCreatedAt());
                            return new ResponseEntity(response, HttpStatus.OK);
                        }catch (ConstraintViolationException e){
                            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
                        }
                    }else{
                        return new ResponseEntity("Passcode Must Contain :\n" +
                                "* only and only 4 Digits", HttpStatus.BAD_REQUEST);
                    }
                } catch (ConstraintViolationException e) {
                    return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
                }
            }else{
                return new ResponseEntity("Passcode Must Contain :\n" +
                        "* only and only 4 Digits", HttpStatus.BAD_REQUEST);
            }
    }





    // Get User By ID //
    @ApiOperation(value = "Get User By ID", response = User.class)
    @GetMapping(value = "getUser/{id}")
    public ResponseEntity<User> getUserBiId(@PathVariable(value = "id") String id){
        User userData = userService.getUserById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("id",userData.getId());
        response.put("firstName", userData.getFirstName());
        response.put("lastName",userData.getLastName());
        response.put("nationality",userData.getNationality());
        response.put("phoneNumber", userData.getPhoneNumber());
        response.put("address", userData.getAddress());
        response.put("roles",userData.getRoles());
        response.put("email",userData.getEmail());
        response.put("cin", userData.getCin());
        response.put("phoneVerified", userData.isPhoneVerified());
        response.put("mailVerified",userData.isMailVerified());
        response.put("acountVerified",userData.isAcountVerified());
        response.put("avatar", userData.getAvatar());
        response.put("birthDate",userData.getBirthDate());
        response.put("CreatedAt",userData.getCreatedAt());
            return new ResponseEntity<>(userData, HttpStatus.OK);
    }

//    // Get User By Account ID //
//    @ApiOperation(value = "Get User By account", response = User.class)
//    @GetMapping(value = "getUserByAccount/{account}")
//    public ResponseEntity<User> getUserByAccount(@PathVariable(value = "account") String account){
//        ResponseEntity<Account UserAccount = accountController.getAccountBiId(account);
//        User userData = userService.getUserByAccount(UserAccount);
//        Map<String, Object> response = new HashMap<>();
//        response.put("id",userData.getId());
//        response.put("firstName", userData.getFirstName());
//        response.put("lastName",userData.getLastName());
//        response.put("nationality",userData.getNationality());
//        response.put("phoneNumber", userData.getPhoneNumber());
//        response.put("address", userData.getAddress());
//        response.put("roles",userData.getRoles());
//        response.put("email",userData.getEmail());
//        response.put("cin", userData.getCin());
//        response.put("phoneVerified", userData.isPhoneVerified());
//        response.put("mailVerified",userData.isMailVerified());
//        response.put("acountVerified",userData.isAcountVerified());
//        response.put("avatar", userData.getAvatar());
//        response.put("birthDate",userData.getBirthDate());
//        response.put("CreatedAt",userData.getCreatedAt());
//        return new ResponseEntity<>(userData, HttpStatus.OK);
//    }

    // Check User existance By PHONE NUMBER //
    @ApiOperation(value = "Get User By Phone number", response = User.class)
    @GetMapping(value = "getUserByPhone/{phoneNumber}")
    public ResponseEntity<User> TestUserExistanceByphoneNumber(@PathVariable(value = "phoneNumber") String phoneNumber){
        boolean userData = userService.getUserByphoneNumber(phoneNumber);
        Map<String, Object> response = new HashMap<>();
        if (userData){
            response.put("Status", true);
            return new ResponseEntity(response, HttpStatus.OK);
        }
        else{
            response.put("Status", false);
            return new ResponseEntity(response, HttpStatus.NOT_FOUND);
        }
    }


    // Get User as object By PHONE NUMBER //
    @ApiOperation(value = "Get User By Phone number", response = User.class)
    @GetMapping(value = "getUserObjectByPhoneNumber/{phoneNumber}")
    public ResponseEntity<User> getuserbyphone(@PathVariable(value = "phoneNumber") String phoneNumber){
        User userData = userService.getUserAsObjectByphoneNumber(phoneNumber);
        Map<String, Object> response = new HashMap<>();
        response.put("id",userData.getId());
        response.put("firstName", userData.getFirstName());
        response.put("lastName",userData.getLastName());
        response.put("nationality",userData.getNationality());
        response.put("phoneNumber", userData.getPhoneNumber());
        response.put("address", userData.getAddress());
        response.put("roles",userData.getRoles());
        response.put("email",userData.getEmail());
        response.put("cin", userData.getCin());
        response.put("phoneVerified", userData.isPhoneVerified());
        response.put("mailVerified",userData.isMailVerified());
        response.put("acountVerified",userData.isAcountVerified());
        response.put("avatar", userData.getAvatar());
        response.put("birthDate",userData.getBirthDate());
        response.put("CreatedAt",userData.getCreatedAt());
        return new ResponseEntity(response, HttpStatus.OK);
    }

    // Update Password
    @PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Update User Password", response = User.class)
    @PatchMapping("/updatePassword/{id}")
    public ResponseEntity<String> updatePasscode(@RequestBody UserPasswordDAO user, @PathVariable("id") String id){
        Optional<User> dbUser = userRepository.findById(id);
        if(dbUser.isPresent()){
            String oldPasswordDB = dbUser.get().getCodePIN();
            String oldPassword = user.getOldCodePIN();
           if( passwordEncoder.matches(user.getOldCodePIN(),oldPasswordDB) && user.getNewCodePIN().equals(user.getConfirmNewCodePIN()) && user.getNewCodePIN().length()==4 ){
               User userToEdit = dbUser.get();
               Pattern p = Pattern.compile("[0-9]");
               Matcher m = p.matcher(user.getNewCodePIN());
               boolean b = m.find();
               if (b) {
                   userToEdit.setCodePIN(passwordEncoder.encode(user.getNewCodePIN()));
                   this.userRepository.save(userToEdit);
               }else{
                   return new ResponseEntity("Operation Failed, For Security reasons, Passcode must have a  of \n" +
                           "- 4 Digits \n", HttpStatus.BAD_REQUEST);
                    }


           }else{
               return new ResponseEntity("Operation Failed, Old and new Passcode does not match Or PassCode is Not 4 Digits !", HttpStatus.BAD_REQUEST);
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
    public ResponseEntity deleteUserById(@PathVariable String id) throws Exception {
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
   //@PreAuthorize("hasAuthority('USER')")
    @ApiOperation(value = "Update User By ID", response = User.class)
   @RequestMapping(value = "/Update/{id}" , method = RequestMethod.POST, consumes = { "multipart/form-data" })
            public ResponseEntity<Map<String, Object>> updateAdressEmailAndAvatar(@ModelAttribute UpdateUserInfoDAO updateInfo,  @PathVariable("id") String id){
        Optional<User> dbUser = userRepository.findById(id);
        if(dbUser.isPresent()){
            User userToEdit = dbUser.get();
            StringBuilder fileNames = new StringBuilder();
            String uploadDir = "/Users/macbookpro/Downloads/Developer/Uploads/"+dbUser.get().getId()+"/";
            String filename = "Avatar";
            if(updateInfo.getFiles() != null){
                for (MultipartFile file : updateInfo.getFiles()) {
                    fileNames.append(file.getOriginalFilename()+" ");
                    try {
                            if(!Files.isDirectory(Paths.get("/Users/macbookpro/Downloads/Developer/Uploads/"+dbUser.get().getId()+"/"))){
                                Files.createDirectory(Path.of("/Users/macbookpro/Downloads/Developer/Uploads/"+dbUser.get().getId()+"/"));
                            }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                storageService.save(updateInfo.getFiles()[0],uploadDir,filename);
                userToEdit.setAvatar(uploadDir+filename+"."+FilenameUtils.getExtension(updateInfo.getFiles()[0].getOriginalFilename()));
            }



            userToEdit.setEmail(updateInfo.getEmail());
            userToEdit.setAddress(updateInfo.getAddress());
            this.userRepository.save(userToEdit);

            return new ResponseEntity(userToEdit, HttpStatus.OK);



        }
        else {
            Map<String, Object> response = new HashMap<>();
            response.put("message","User Not Found" );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }


    @ApiOperation(value = "update email and address User By ID", response = User.class)
    @PatchMapping("/updateAddressAndMail/{id}")
    public ResponseEntity updateAddressAndMail(@RequestBody UpdateUserInfoDAO updateInfo,@PathVariable String id) throws Exception {
        Optional<User> dbUser = userRepository.findById(id);
        // Modify the values of the Ordnance object retrieved from the database
        if(dbUser.isPresent()){
            System.out.println("founded");
            User userToEdit = dbUser.get();
            userToEdit.setFirstName(updateInfo.getFirstName());
            userToEdit.setLastName(updateInfo.getLastName());
            userToEdit.setEmail(updateInfo.getEmail());
            userToEdit.setAddress(updateInfo.getAddress());
            this.userRepository.save(userToEdit);
            return ResponseEntity.ok(dbUser.get());
        }
        else {
            System.out.println("not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    // Update User Verifications
   // @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "activate User By ID", response = User.class)
    @PatchMapping("/Verify/{id}")
    public ResponseEntity<String> ActivateUserMailPhoneAccount(@RequestBody UserVerifiyInfos userverification, @PathVariable("id") String id){
        Optional<User> dbUser = userRepository.findById(id);
        // Modify the values of the Ordnance object retrieved from the database
        if(dbUser.isPresent()){
            User userToEdit = dbUser.get();
            userToEdit.setAcountVerified(userverification.isAcountVerified());
            this.userRepository.save(userToEdit);
            return ResponseEntity.ok("Verifications for user " + userToEdit.getFirstName() +" with id : "+userToEdit.getId()+" was successfully updated.");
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
                String uploadDir = "/Users/macbookpro/Downloads/Developer/Uploads/";
                String filename = "Avatar";
                storageService.save(file,uploadDir,filename);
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
//    @PreAuthorize("hasAuthority('ADMIN')")
    @ApiOperation(value = "Count All Users", response = User.class)
    @GetMapping(value = "/Count")
    public ResponseEntity<Map<String, Object>> Count() {
        Map<String, Object> response = new HashMap<>();
        response.put("Users",userRepository.count() );
         return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
