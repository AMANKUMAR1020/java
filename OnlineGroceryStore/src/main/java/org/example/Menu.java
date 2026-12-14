package org.example;

import java.util.List;
import java.util.Scanner;

import database.DataStore;
import model.CartItem;
import model.Product;
import service.AuthenticationService;
import service.CartService;
import service.ProductService;


public class Menu {

    Scanner sc = new Scanner(System.in);

    AuthenticationService authService = new AuthenticationService();

    private void customerRegisterMenu(){
        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        authService.registerCustomer(username,password);

        System.out.println("Registration Successful");

    }

    private void adminRegisterMenu(){

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        authService.registerAdmin(username,password);

        System.out.println("Registration Successful");
    }

    private void adminLoginMenu(){

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        boolean success = authService.loginAdmin(username,password);

        if(success){

            adminDashboard();

        }else{

            System.out.println("Invalid Credentials");
        }

    }

    private void customerLoginMenu(){

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        boolean success = authService.loginCustomer(username,password);

        if(success){

            customerDashboard();

        }else{

            System.out.println("Invalid Credentials");
        }
    }

    private void addProductMenu(){

        System.out.print("Product Name : ");
        String name=sc.next();

        System.out.print("Price : ");
        double price=sc.nextDouble();

        System.out.print("Quantity : ");
        int quantity=sc.nextInt();

        ProductService productService = new ProductService();

        productService.addProduct(name,price,quantity);

    }

    private void deleteProductMenu(){

        System.out.print("Product Name : ");
        String name=sc.next();

        ProductService productService = new ProductService();

        productService.deleteProduct(name);

    }

    private void updateProductMenu(){
        System.out.print("Old Product Name : ");
        String oldName=sc.next();

        System.out.print("Product Name : ");
        String name=sc.next();

        System.out.print("Price : ");
        double price=sc.nextDouble();

        System.out.print("Quantity : ");
        int quantity=sc.nextInt();

        ProductService productService = new ProductService();

        productService.updateProduct(oldName,name,price,quantity);

    }

    private void viewProductsMenu(){
        ProductService productService = new ProductService();

        productService.viewProduct();
    }

    private void viewProducts(){
        viewProductsMenu();
    }


    private void addToCart(){

        System.out.print("Item Name : ");
        String name=sc.next();

        System.out.print("Quantity : ");
        int quantity=sc.nextInt();

        List<Product> ProductList = DataStore.products;
        CartItem cart = null;

        for(Product product : ProductList){
            if(product.getName().equals(name) && product.getQuantity() > quantity){
                cart = new CartItem(product.getName(), product.getPrice(), product.getQuantity());
                break;
            }
        }

        if(cart == null){
            System.out.print("Invalid Credentails ");
            return ;
        }
    }

    private void removeFromCart(){

    }

    private void checkout(){

    }

    private void viewHistory(){

    }

    private void adminDashboard(){

        while(true){

            System.out.println();
            System.out.println("===== ADMIN DASHBOARD =====");
            System.out.println("1 Add Product");
            System.out.println("2 Delete Product");
            System.out.println("3 Update Product");
            System.out.println("4 View Products");
            System.out.println("5 Logout");

            int choice=sc.nextInt();

            switch(choice){

                case 1:
                    addProductMenu();
                    break;

                case 2:
                    deleteProductMenu();
                    break;

                case 3:
                    updateProductMenu();
                    break;

                case 4:
                    viewProductsMenu();
                    break;

                case 5:
                    return;
            }

        }

    }

    private void customerDashboard(){

        while(true){

            System.out.println();
            System.out.println("===== CUSTOMER DASHBOARD =====");
            System.out.println("1 viewProducts");
            System.out.println("2 addToCart");
            System.out.println("3 removeFromCart");
            System.out.println("4 viewHistory");
            System.out.println("5 checkout");
            System.out.println("6 Logout");

            int choice=sc.nextInt();

            switch(choice){

                case 1:
                    viewProducts();
                    break;

                case 2:
                    addToCart();
                    break;

                case 3:
                    removeFromCart();
                    break;

                case 4:
                    checkout();
                    break;

                case 5:
                    viewHistory();

                case 6:
                    return;
            }

        }
    }

    public void start() {

        while(true){

            System.out.println("\n===== ONLINE GROCERY STORE =====");
            System.out.println("1. Admin Register");
            System.out.println("2. Admin Login");
            System.out.println("3. Customer Register");
            System.out.println("4. Customer Login");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    adminRegisterMenu();
                    break;

                case 2:
                    adminLoginMenu();
                    break;

                case 3:
                    customerRegisterMenu();
                    break;

                case 4:
                    customerLoginMenu();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("please choose options");
            }
        }
    }

}