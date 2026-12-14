package model;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private String username;

    private List<CartItem> items;

    public Cart(String username){

        this.username = username;

        items = new ArrayList<>();
    }

    public List<CartItem> getItems(){

        return items;

    }

    public double getTotal(){

        double total = 0;

        for(CartItem item : items){

            total += item.getTotalPrice();

        }

        return total;

    }

    public void clearCart(){

        items.clear();

    }

}