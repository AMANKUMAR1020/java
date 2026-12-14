package com.example.service1.service.user;
import com.example.service1.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;


@Service
public class UserService {

    private RestClient restClient;

    public UserService(){
        this.restClient = RestClient.create();
    }

    public String getAllUsers() {
        return restClient.get()
                .uri("https://dummyjson.com/users")
                .retrieve()
                .body(String.class);
    }

    public String welcomePage() throws IOException {
        ClassPathResource resource = new ClassPathResource("static/welcomePage.html");
        try (Scanner scanner = new Scanner(resource.getInputStream(), StandardCharsets.UTF_8.name())) {
            return scanner.useDelimiter("\\A").next();
        }
    }

    public String getUserById(@PathVariable String id){
        return "getUserById(id)";
    }

    public String saveUser(@RequestBody User user){
        return "saveUser(user)";
    }

    public String updateUser(@PathVariable String id, @RequestBody User user){
        return "updateUser(id,user)";
    }

    public String deleteUser(@PathVariable String id){
        return "deleteUser(id)";
    }


}
