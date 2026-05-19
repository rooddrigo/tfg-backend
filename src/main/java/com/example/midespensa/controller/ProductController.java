package com.example.midespensa.controller;

import com.example.midespensa.controllerdto.ProductDTO;
import com.example.midespensa.entities.ProductEntity;
import com.example.midespensa.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pantries")
public class ProductController {

    @Autowired
    private ProductService productService;

    // 1. VER
    @GetMapping("/{pantryId}/products")
    public ResponseEntity<List<ProductEntity>> getProductsByPantry(@PathVariable Integer pantryId) {
        List<ProductEntity> products = productService.getProductsByPantry(pantryId);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    // 2. CREAR
    @PostMapping("/{pantryId}/products")
    public ResponseEntity<ProductEntity> addProduct(@PathVariable Integer pantryId, @RequestBody ProductDTO productDTO) {
        productDTO.setPantryId(pantryId);
        ProductEntity newProduct = productService.addProduct(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    // 3. BORRAR
    @DeleteMapping("/{pantryId}/products/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer pantryId, @PathVariable Integer productId) {
        boolean deleted = productService.deleteProduct(productId);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // 4. ACTUALIZAR (¡El que nos daba el 405!)
    @PutMapping("/{pantryId}/products/{productId}")
    public ResponseEntity<ProductEntity> updateProduct(
            @PathVariable Integer pantryId,
            @PathVariable Integer productId,
            @RequestBody ProductDTO productDTO) {

        ProductEntity updatedProduct = productService.updateQuantity(productId, productDTO.getQuantity());
        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        }
        return ResponseEntity.notFound().build();
    }
}