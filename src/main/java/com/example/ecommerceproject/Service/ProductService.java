package com.example.ecommerceproject.Service;

import com.example.ecommerceproject.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {

    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getAllProduct(){
        return products;
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public boolean updateProduct(String id, Product product){
        for (int i = 0; i < products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.set(i, product);
                return true;
            }
        }
        return false;
    }

    public boolean deleteProduct(String id){
        for (int i = 0; i < products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public Product getProductById(String id){
        for (Product product : products){
            if (product.getId().equals(id)){
                return product;
            }
        }
        return null;
    }

    public ArrayList<Product> getProductsByCategory(String categoryId){
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products){
            if (product.getCategoryID().equals(categoryId)){
                result.add(product);
            }
        }
        return result;
    }

    public ArrayList<Product> getProductsByPrice(int min, int max){
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products){
            if (product.getPrice() >= min && product.getPrice() <= max){
                result.add(product);
            }
        }
        return result;
    }

    public ArrayList<Product> searchProduct(String name){
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products){
            if (product.getName().toLowerCase().contains(name.toLowerCase())){
                result.add(product);
            }
        }
        return result;
    }
}