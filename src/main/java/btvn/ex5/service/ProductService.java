package btvn.ex5.service;

import btvn.ex5.exception.ProductNotFoundException;
import btvn.ex5.model.Product;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products =
            new ArrayList<>();

    private Long currentId = 1L;

    // GET ALL
    public List<Product> getAllProducts() {
        return products;
    }

    // GET BY ID
    public Product getProductById(Long id) {

        return products.stream()
                .filter(product ->
                        product.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id = " + id
                        ));
    }

    // ADD
    public Product addProduct(Product product) {

        product.setId(currentId++);

        products.add(product);

        return product;
    }

    // DELETE
    public void deleteProduct(Long id) {

        Product product =
                getProductById(id);

        products.remove(product);
    }
}