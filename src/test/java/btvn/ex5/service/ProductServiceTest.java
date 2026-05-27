package btvn.ex5.service;

import btvn.ex5.exception.ProductNotFoundException;
import btvn.ex5.model.Product;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {

        productService = new ProductService();

        productService.addProduct(
                new Product(
                        null,
                        "Laptop",
                        2000.0,
                        5
                )
        );
    }

    // 1
    @Test
    void getAll_ReturnNonEmptyList() {

        List<Product> products =
                productService.getAllProducts();

        assertFalse(products.isEmpty());
    }

    // 2
    @Test
    void getById_Found() {

        Product product =
                productService.getProductById(1L);

        assertEquals(
                "Laptop",
                product.getName()
        );
    }

    // 3
    @Test
    void getById_NotFound() {

        assertThrows(
                ProductNotFoundException.class,
                () -> productService
                        .getProductById(999L)
        );
    }

    // 4
    @Test
    void addProduct_Success() {

        Product product = new Product(
                null,
                "Phone",
                1000.0,
                10
        );

        Product saved =
                productService.addProduct(product);

        assertNotNull(saved.getId());
    }

    // 5
    @Test
    void deleteProduct_Success() {

        productService.deleteProduct(1L);

        assertEquals(
                0,
                productService
                        .getAllProducts()
                        .size()
        );
    }
}