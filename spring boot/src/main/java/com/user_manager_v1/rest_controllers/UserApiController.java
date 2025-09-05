package com.user_manager_v1.rest_controllers;

import com.user_manager_v1.models.User;
import com.user_manager_v1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class UserApiController {
    @Autowired
    UserService userService;
    @PostMapping("/user/users")
    public ResponseEntity<User> authenticateUser( ){
        String first_name = userService.getfirstname();
        String last_name = userService.getlastname();
        String email = userService.getemail();


        User User=new User();
        User.setFirst_name(first_name);
        User.setLast_name(last_name);
        User.setEmail(email);



        return new ResponseEntity(User, HttpStatus.OK);

    }

    @GetMapping("/test")
    public String testEndpoint(){
        return "Test end point is working";
    }
}