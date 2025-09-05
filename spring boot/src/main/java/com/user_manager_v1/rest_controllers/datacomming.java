package com.user_manager_v1.rest_controllers;
import com.user_manager_v1.models.SensorData;
import com.user_manager_v1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;





@RestController
@RequestMapping("/api/data")
public class datacomming {
    @Autowired
    UserService userService;
    @PostMapping("/user/test")
    public ResponseEntity registerNewUser(@RequestParam("fumee")String fumee,
                                          @RequestParam("ultrason1")String ultrason1,
                                          @RequestParam("ultrason2")String ultrason2){

        // Register New User:

       // return new ResponseEntity<>("successssssss", HttpStatus.OK);

        int result = userService.registerdata(fumee,ultrason1,ultrason2);
        if(result != 1){
            return new ResponseEntity<>("failed", HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>("successssssss", HttpStatus.OK);
    }}
