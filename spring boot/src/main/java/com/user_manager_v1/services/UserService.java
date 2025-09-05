package com.user_manager_v1.services;

import com.user_manager_v1.models.SensorData;
import com.user_manager_v1.models.User;
import com.user_manager_v1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public int registerNewUserServiceMethod(String fname, String lname, String email, String password){
        return userRepository.registerNewUser(fname,lname,email,password);
    }
    public int registerdata( String fum,String ult1,String ult2){
        return  userRepository.registerNewdata(fum,ult1,ult2);
    }
    // End Of Register New User Service Method.


    public List<String> checkUserEmail(String email){
        return userRepository.checkUserEmail(email);
    }
    // End Of Check User Email Services Method.
    public SensorData getDetailsfumee( ){
        return userRepository.getlastfumee();
    }
    public int getDetailsultrason(){
        return userRepository.getlastultrason();
    }


    public String checkUserPasswordByEmail(String email){
        return userRepository.checkUserPasswordByEmail(email);
    }
    // End Of Check User Password Services Method.

    public User getUserDetailsByEmail(String email){
        return userRepository.GetUserDetailsByEmail(email);
    }

    public String getfumee(){
        return userRepository.Getfumee();
    }
    public String getultrason1(){
        return userRepository.Getultrason1();
    }
    public String getultrason2(){
        return userRepository.Getultrason2();
    }
    public String getfirstname(){
        return userRepository.Getfirstname();
    }
    public String getlastname(){
        return userRepository.Getlastname();
    }
    public String getemail(){
        return userRepository.Getemail();
    }

}
