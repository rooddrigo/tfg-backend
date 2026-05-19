package com.example.midespensa.service;

import com.example.midespensa.controllerdto.ProductDTO;
import com.example.midespensa.dao.ProductDAO;
import com.example.midespensa.entities.PantryEntity;
import com.example.midespensa.entities.ProductEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductDAO productDAO;

    // 1. Ver productos de una despensa
    public List<ProductEntity> getProductsByPantry(Integer pantryId) {
        return productDAO.findByPantryId(pantryId);
    }

    // 2. Borrar un producto por su ID
    public boolean deleteProduct(Integer productId) {
        if (productDAO.existsById(productId)) {
            productDAO.deleteById(productId);
            return true;
        }
        return false;
    }

    // 3. Añadir un producto a través de un DTO
    public ProductEntity addProduct(ProductDTO dto) {
        ProductEntity newProduct = new ProductEntity();
        newProduct.setName(dto.getName());
        newProduct.setQuantity(dto.getQuantity());
        newProduct.setPurchaseDate(dto.getPurchaseDate());

        PantryEntity pantryReference = new PantryEntity();
        pantryReference.setId(dto.getPantryId());
        newProduct.setPantry(pantryReference);

        return productDAO.save(newProduct);
    }

    // 4. ACTUALIZAR (¡La que nos faltaba!)
    public ProductEntity updateQuantity(Integer productId, Integer newQuantity) {
        Optional<ProductEntity> optionalProduct = productDAO.findById(productId);

        if (optionalProduct.isPresent()) {
            ProductEntity product = optionalProduct.get();
            product.setQuantity(newQuantity);
            return productDAO.save(product);
        }
        return null; // Devuelve nulo si el producto no existe
    }
}