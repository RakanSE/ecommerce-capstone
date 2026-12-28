package com.example.ecommerceproject.Controller;

import com.example.ecommerceproject.Api.ApiResponse;
import com.example.ecommerceproject.Model.MerchantStock;
import com.example.ecommerceproject.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchantStock(){
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStock());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("Stock added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdate = merchantStockService.updateMerchantStock(id, merchantStock);
        if (isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("Stock Updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Stock not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        boolean isDeleted = merchantStockService.deleteMerchantStock(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Stock Deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Stock not found"));
    }

    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount){
        String result = merchantStockService.addStock(productId, merchantId, amount);
        if (result.equals("Stock Added")){
            return ResponseEntity.status(200).body(new ApiResponse(result));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

    @GetMapping("/merchant/{merchantId}")
    public ResponseEntity<?> getMerchantStocks(@PathVariable String merchantId){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks(merchantId));
    }
}