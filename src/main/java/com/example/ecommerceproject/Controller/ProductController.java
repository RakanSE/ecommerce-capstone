package com.example.ecommerceproject.Controller;

import com.example.ecommerceproject.Api.ApiResponse;
import com.example.ecommerceproject.Model.Product;
import com.example.ecommerceproject.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProduct(){
        return ResponseEntity.status(200).body(productService.getAllProduct());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        productService.addProduct(product);
        return ResponseEntity.status(200).body(new ApiResponse("Product added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @RequestBody @Valid Product product, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdate = productService.updateProduct(id, product);
        if (isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("Product Updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id){
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Product Deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String categoryId){
        return ResponseEntity.status(200).body(productService.getProductsByCategory(categoryId));
    }

    @GetMapping("/price/{min}/{max}")
    public ResponseEntity<?> getProductsByPrice(@PathVariable int min, @PathVariable int max){
        return ResponseEntity.status(200).body(productService.getProductsByPrice(min, max));
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<?> searchProduct(@PathVariable String name){
        return ResponseEntity.status(200).body(productService.searchProduct(name));
    }

}