package com.demo.repo;

import com.demo.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomProductRepository {

    public List<Product> getProductsByName(String name);
}
