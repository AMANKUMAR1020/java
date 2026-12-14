package service;

import model.*;

import repository.CartRepository;

public class CartService {

    CartRepository repository = new CartRepository();

    public void addProduct(String username, Product product, int quantity){

        Cart cart = repository.getCart(username);

        cart.getItems().add(new CartItem(product,quantity));

    }

    private void addToCart(){

        System.out.print("Username : ");

        String username = sc.next();


        System.out.print("Product Name : ");

        String name = sc.next();

        System.out.print("Quantity : ");

        int quantity = sc.nextInt();

        Product product = null;

        for(Product p : DataStore.products){

            if(p.getName().equalsIgnoreCase(name)){
                product = p;
                break;

            }

        }

        if(product == null){
            System.out.println("Product not found");
            return;

        }

        if(product.getQuantity() < quantity){
            System.out.println("Not enough stock");
            return;

        }

        addProduct(username, product, quantity);

        System.out.println("Added Successfully");

    }

    private void viewCart(){

        Cart cart = cartRepository.getCart(currentCustomerId);

        System.out.println("------ CART ------");

        for(CartItem item : cart.getItems()){

            System.out.println(item.getProduct().getName());

            System.out.println(item.getQuantity());

            System.out.println(item.getTotalPrice());

            System.out.println();

        }

        System.out.println("Total = " + cart.getTotal());

    }

    public void removeProduct(String customerId,
                              String productName){

        Cart cart = repository.getCart(customerId);

        cart.getItems().removeIf(item ->
                item.getProduct()
                        .getName()
                        .equalsIgnoreCase(productName));

    }


    public void checkout(String customerId){

        Cart cart = repository.getCart(customerId);

        // create Order

        // reduce stock

        // save history

        cart.clearCart();

    }



}