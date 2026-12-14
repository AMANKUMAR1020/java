package repository;

import database.DataStore;
import model.Cart;

public class CartRepository {

    public Cart getCart(String username){

        if(!DataStore.carts.containsKey(username)){

            DataStore.carts.put(username,new Cart(username));

        }

        return DataStore.carts.get(username);

    }

}