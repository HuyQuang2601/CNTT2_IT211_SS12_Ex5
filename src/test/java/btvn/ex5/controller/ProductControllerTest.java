package btvn.ex5.controller;

import btvn.ex5.exception.ProductNotFoundException;
import btvn.ex5.model.Product;
import btvn.ex5.service.ProductService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet
        .WebMvcTest;

import org.springframework.http.MediaType;

import org.springframework.test.context.bean.override.mockito
        .MockitoBean;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request
        .MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result
        .MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    // 6
    @Test
    void testGetAll() throws Exception {

        List<Product> products = List.of(
                new Product(
                        1L,
                        "Laptop",
                        2000.0,
                        5
                )
        );

        when(productService.getAllProducts())
                .thenReturn(products);

        mockMvc.perform(
                        get("/api/products")
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$[0].name")
                                .value("Laptop")
                );
    }

    // 7
    @Test
    void testGetById_404() throws Exception {

        when(productService.getProductById(999L))
                .thenThrow(
                        new ProductNotFoundException(
                                "Not found"
                        )
                );

        mockMvc.perform(
                        get("/api/products/999")
                )
                .andExpect(status().isNotFound());
    }

    // 8
    @Test
    void testPost_201() throws Exception {

        Product product = new Product(
                1L,
                "Phone",
                1000.0,
                10
        );

        when(productService.addProduct(
                any(Product.class)
        )).thenReturn(product);

        mockMvc.perform(
                        post("/api/products")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper
                                                .writeValueAsString(
                                                        product
                                                )
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(
                        jsonPath("$.id")
                                .value(1L)
                );
    }

    // 9
    @Test
    void testDelete_204() throws Exception {

        mockMvc.perform(
                        delete("/api/products/1")
                )
                .andExpect(status().isNoContent());
    }
}