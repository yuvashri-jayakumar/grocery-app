package com.demo.service;

import com.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductService {

    public List<Product> getProducts();

    public List<Product> getProductsByName(String name) ;
    public Product addProduct(Product product);

    public Product updateProduct(Product product);

    public void deleteProduct(String id);
}
