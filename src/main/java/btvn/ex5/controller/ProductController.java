package btvn.ex5.controller;

import btvn.ex5.model.Product;
import btvn.ex5.service.ProductService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(
            ProductService productService
    ) {
        this.productService = productService;
    }

    // GET ALL
    @GetMapping(
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public ResponseEntity<List<Product>>
    getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts()
        );
    }

    // GET BY ID
    @GetMapping(
            value = "/{id}",
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public ResponseEntity<Product>
    getProductById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                productService.getProductById(id)
        );
    }

    // POST
    @PostMapping(
            consumes = {
                    "application/json",
                    "application/xml"
            },
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public ResponseEntity<Product>
    addProduct(
            @RequestBody Product product
    ) {

        return new ResponseEntity<>(
                productService.addProduct(product),
                HttpStatus.CREATED
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteProduct(
            @PathVariable Long id
    ) {

        productService.deleteProduct(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}