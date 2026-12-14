package com.example.service1.repository.auth;

import com.example.service1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<User, String> {

    public boolean UserExistByMail(String mail);
    public boolean UserExistByUsername(String username);
    public boolean UserExistById(String id);
    public User save(User user);
    public User getUserByUsername(String username);

}
