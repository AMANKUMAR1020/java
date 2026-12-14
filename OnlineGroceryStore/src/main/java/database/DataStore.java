package database;

import model.Admin;
import model.Cart;
import model.Customer;
import model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {

    public static List<Product> products = new ArrayList<>();

    public static List<Admin> admins = new ArrayList<>();

    public static List<Customer> customers = new ArrayList<>();

    public static Map<String, Cart> carts = new HashMap<>();

}