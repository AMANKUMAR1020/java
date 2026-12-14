package service;

import model.Admin;
import model.Customer;
import repository.UserRepository;

public class AuthenticationService {

    UserRepository userRepo = new UserRepository();

    public void registerAdmin(String username,String password){

        Admin admin = new Admin(username,password);

        userRepo.saveAdmin(admin);
    }

    public boolean loginAdmin(String username,String password){

        return userRepo.checkAdmin(username,password);

    }

    public void registerCustomer(String username,String password){

        Customer customer = new Customer(username,password);

        userRepo.saveCustomer(customer);
    }

    public boolean loginCustomer(String username,String password){

        return userRepo.checkCustomer(username,password);

    }

}