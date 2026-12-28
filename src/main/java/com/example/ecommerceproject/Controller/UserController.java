package com.example.ecommerceproject.Controller;

import com.example.ecommerceproject.Api.ApiResponse;
import com.example.ecommerceproject.Model.User;
import com.example.ecommerceproject.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUser(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdate = userService.updateUser(id, user);
        if (isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("User Updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        boolean isDeleted = userService.deleteUser(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("User Deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId){
        String result = userService.buyProduct(userId, productId, merchantId);
        if (result.equals("Product purchased")){
            return ResponseEntity.status(200).body(new ApiResponse(result));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

    @PutMapping("/top-up/{userId}/{amount}")
    public ResponseEntity<?> topUpBalance(@PathVariable String userId, @PathVariable int amount){
        String result = userService.topUpBalance(userId, amount);
        if (result.equals("Balance updated")){
            return ResponseEntity.status(200).body(new ApiResponse(result));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

}
