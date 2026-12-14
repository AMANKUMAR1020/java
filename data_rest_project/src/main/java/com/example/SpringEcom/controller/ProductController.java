package com.example.SpringEcom.controller;

import com.example.SpringEcom.model.Product;
import com.example.SpringEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {

        Product product = productService.getProductById(id);

        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
        Product product = productService.getProductById(productId);
        return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
    }

    @PostMapping(value="/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(
            @RequestPart("product") String productJson,
            @RequestPart("imageFile") MultipartFile imageFile) {

        try {
            Product product = objectMapper.readValue(productJson, Product.class);
            Product saved = productService.addProduct(product, imageFile);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    @PutMapping(value="/product/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateProduct(
            @PathVariable int id,
            @RequestPart("product") String productJson,
            @RequestPart("imageFile") MultipartFile imageFile) {

        try {
            Product product = objectMapper.readValue(productJson, Product.class);
            Product updateProduct = productService.updateProduct(product, imageFile);
            return new ResponseEntity<>("Updated", HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product = productService.getProductById(id);
        if(product != null){
            productService.deleteProduct(id);
            return new ResponseEntity<>("Delete", HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        List<Product> products = productService.searchProducts(keyword);
        System.out.println("search with "+ keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}

















//package com.example.SpringEcom.controller;
//
//import com.example.SpringEcom.model.Product;
//import com.example.SpringEcom.service.ProductService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.http.MediaType;
//import tools.jackson.databind.ObjectMapper;
//
//import java.io.IOException;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin
//public class ProductController {
//
//    @Autowired
//    private ProductService productService;
//
//    @GetMapping("/products")
//    public ResponseEntity<List<Product>> getProducts() {
//        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
//    }
//
//    @GetMapping("/product/{id}")
//    public ResponseEntity<Product> getProductById(@PathVariable int id) {
//
//        Product product = productService.getProductById(id);
//
//        if (product != null) {
//            return new ResponseEntity<>(product, HttpStatus.OK);
//        } else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }
//
////    @PostMapping("/product")
////    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {
////        Product savedProduct = null;
////        try {
////            savedProduct = productService.addProduct(product, imageFile);
////            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
////        } catch (IOException e) {
////            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
////        }
////    }
//
//
////    @PostMapping(value = "/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    public ResponseEntity<?> addProduct(
////            @RequestPart("product") Product product,
////            @RequestPart("imageFile") MultipartFile imageFile) {
////
////        try {
////            Product saved = productService.addProduct(product, imageFile);
////            return new ResponseEntity<>(saved, HttpStatus.CREATED);
////        } catch (IOException e) {
////            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
////        }
////    }
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @PostMapping(value="/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<?> addProduct(
//            @RequestPart("product") String productJson,
//            @RequestPart("imageFile") MultipartFile imageFile) {
//
//        try {
//            Product product = objectMapper.readValue(productJson, Product.class);
//            Product saved = productService.addProduct(product, imageFile);
//            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(e.getMessage());
//        }
//    }
//}















//package com.example.SpringEcom.controller;
//
//import com.example.SpringEcom.model.Product;
//import com.example.SpringEcom.service.ProductService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin
//public class ProductController {
//
//    @Autowired
//    private ProductService productService;
//
//    @GetMapping("/products")
//    public ResponseEntity<List<Product>> getProducts(){
//        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
//    }
//
//    @GetMapping("/product/{id}")
//    public ResponseEntity<Product> getProductById(@PathVariable int id){
//        Product product = productService.getAllProductById(id);
//
//        if(product != null)
//            return new ResponseEntity<>(product, HttpStatus.OK);
//        else
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//
//
////    @PostMapping("/product")
////    public ResponseEntity<?> addProduct(@RequestBody Product product){
////    }
//
//    @PostMapping("/product")
//    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile image) throws IOException {
//        Product savedProduct = productService.addProduct(product, image);
//        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
//    }
//
//}
