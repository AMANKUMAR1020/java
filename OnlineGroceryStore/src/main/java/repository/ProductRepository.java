package repository;

import database.DataStore;
import model.Customer;
import model.Product;

import java.util.List;

public class ProductRepository {

    public void save(Product product){
        DataStore.products.add(product);
    }

    public void delete(String name){

        List<Product> ProductList = DataStore.products;

        for(Product productlist : ProductList){
            if(productlist.getName().equals(name)){
                DataStore.products.remove(productlist);
                break;
            }
        }
    }

    public void update(String oldProductName, Product newProduct){
        List<Product> ProductList = DataStore.products;

        for(Product productlist : ProductList){
            if(productlist.getName().equals(oldProductName)){
                DataStore.products.remove(productlist);
                DataStore.products.remove(newProduct);
                break;
            }
        }
    }

    public void view(){
        List<Product> ProductList = DataStore.products;

        for(Product productlist : ProductList){
            System.out.println(productlist.getName() + " " + productlist.getPrice() + " " + productlist.getQuantity());
        }

    }

}