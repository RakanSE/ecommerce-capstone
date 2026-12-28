package com.example.ecommerceproject.Service;

import com.example.ecommerceproject.Model.Merchant;
import com.example.ecommerceproject.Model.MerchantStock;
import com.example.ecommerceproject.Model.Product;
import com.example.ecommerceproject.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    ArrayList<User> users =new ArrayList<>();

    public ArrayList<User> getAllUsers(){
        return users;
    }

    public void addUser(User user){
        users.add(user);
    }

    public boolean updateUser(String id, User user){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getId().equals(id)){
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getId().equals(id)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public String buyProduct(String userId, String productId, String merchantId){
        User user = null;
        for (User u : users){
            if (u.getId().equals(userId)){
                user = u;
            }
        }
        if (user == null){
            return "User not found";
        }

        Product product = productService.getProductById(productId);
        if (product == null){
            return "Product not found";
        }

        Merchant merchant = merchantService.getMerchantById(merchantId);
        if (merchant == null){
            return "Merchant not found";
        }

        MerchantStock merchantStock = merchantStockService.getStock(productId, merchantId);
        if (merchantStock == null || merchantStock.getStock() < 1){
            return "Product out of stock";
        }

        if (user.getBalance() < product.getPrice()){
            return "Balance is not enough";
        }

        merchantStock.setStock(merchantStock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());
        return "Product purchased";
    }

    public String topUpBalance(String userId, int amount){
        if (amount <= 0){
            return "Amount should be more than zero";
        }
        for (User user : users){
            if (user.getId().equals(userId)){
                user.setBalance(user.getBalance() + amount);
                return "Balance updated";
            }
        }
        return "User not found";
    }
}
