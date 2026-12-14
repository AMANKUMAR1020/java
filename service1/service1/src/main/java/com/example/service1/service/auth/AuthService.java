package com.example.service1.service.auth;

import com.example.service1.dto.LoginRequest;
import com.example.service1.dto.SignupRequest;
import com.example.service1.entity.User;
import com.example.service1.repository.auth.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;

public class AuthService {

    @Autowired
    AuthRepository authRepository;

    private String EncryptPwd(String pwd){
        return "";
    }

    private String DecryptPwd(String pwd){
        return "";
    }

    public User signin(@RequestBody SignupRequest req){
        if(authRepository.UserExistByMail(req.getEmail()) || authRepository.UserExistByUsername(req.getUsername())){
            throw new RuntimeException("Email or Username already registered");
        }
        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(EncryptPwd(req.getEmail()));
        user.setPassword(req.getPassword());
        return authRepository.save(user);
    }

    public User login(@RequestBody LoginRequest req){

        if(!authRepository.UserExistByUsername(req.getUsername())){
            throw new RuntimeException("Email or Username not present ");
        }

        User user = authRepository.getUserByUsername(req.getUsername());
        String decryptPwd = DecryptPwd(req.getPassword());
    }
}

