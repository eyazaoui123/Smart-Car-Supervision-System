package com.user_manager_v1.rest_controllers;

import com.user_manager_v1.models.Login;
import com.user_manager_v1.models.SensorData;
import com.user_manager_v1.models.User;
import com.user_manager_v1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MenuController {

    @Autowired
    UserService userService;

    @PostMapping("/user/data")
    public ResponseEntity<SensorData> authenticateUser( ){
        String fumee = userService.getfumee();
        String ultrason1 = userService.getultrason1();
        String ultrason2 = userService.getultrason2();


        SensorData data=new SensorData();
       // data.setData_id(66);
        data.setFumee(fumee);
        data.setUltrason1(ultrason1);
        data.setUltrason2(ultrason2);



        return new ResponseEntity(data, HttpStatus.OK);

    }
}
