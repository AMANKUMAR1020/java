package com.example.service1.repository.user;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public String getAllUsers(){
        return "getAllUsers()";
    }

}
