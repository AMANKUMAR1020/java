package repository;

import database.DataStore;
import model.Admin;
import model.Customer;

import java.util.List;

public class UserRepository {

    public void saveAdmin(Admin admin){
        DataStore.admins.add(admin);
    }

    public void saveCustomer(Customer customer){
        DataStore.customers.add(customer);
    }


    public boolean checkAdmin(Admin admin){
        List<Admin> AdminList = DataStore.admins;

        for(Admin adminlist : AdminList){
            if(adminlist.equals(admin))
                return true;
        }
        return false;
    }

    public boolean checkCustomer(Customer customer){
        List<Customer> AdminList = DataStore.customers;

        for(Customer customerlist : AdminList){
            if(customerlist.equals(customer))
                return true;
        }
        return false;
    }


    public boolean checkCustomer(String username, String password) {
        List<Customer> CustomerList = DataStore.customers;

        for(Customer customerlist : CustomerList){
            if(customerlist.getUsername().equals(username) && customerlist.getPassword().equals(password))
                return true;
        }

        return false;
    }

    public boolean checkAdmin(String username, String password) {
        List<Admin> AdminList = DataStore.admins;

        for(Admin adminlist : AdminList){
            if(adminlist.getUsername().equals(username) && adminlist.getPassword().equals(password))
                return true;
        }

        return false;
    }
}
