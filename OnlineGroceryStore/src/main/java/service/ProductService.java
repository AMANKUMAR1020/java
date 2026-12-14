package service;

import model.Product;
import repository.ProductRepository;

public class ProductService {

    ProductRepository repository = new ProductRepository();

    public void addProduct(String name,double price,int quantity){

        Product product = new Product(name,price,quantity);

        repository.save(product);

    }

    public void deleteProduct(String name){
        repository.delete(name);
    }

    public void updateProduct(String oldName, String name,double price,int quantity){

        Product product = new Product(name,price,quantity);

        repository.update(oldName, product);
    }

    public void viewProduct(){
        repository.view();
    }

}