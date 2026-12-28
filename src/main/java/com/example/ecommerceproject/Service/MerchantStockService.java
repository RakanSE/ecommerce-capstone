package com.example.ecommerceproject.Service;

import com.example.ecommerceproject.Model.MerchantStock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantStockService {

    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    public ArrayList<MerchantStock> getAllMerchantStock(){
        return merchantStocks;
    }

    public void addMerchantStock(MerchantStock merchantStock){
        merchantStocks.add(merchantStock);
    }

    public boolean updateMerchantStock(String id, MerchantStock merchantStock){
        for (int i = 0; i < merchantStocks.size(); i++){
            if (merchantStocks.get(i).getId().equals(id)){
                merchantStocks.set(i, merchantStock);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchantStock(String id){
        for (int i = 0; i < merchantStocks.size(); i++){
            if (merchantStocks.get(i).getId().equals(id)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }

    public MerchantStock getStock(String productId, String merchantId){
        for (MerchantStock merchantStock : merchantStocks){
            if (merchantStock.getProductId().equals(productId) && merchantStock.getMerchantId().equals(merchantId)){
                return merchantStock;
            }
        }
        return null;
    }

    public String addStock(String productId, String merchantId, int amount){
        if (amount <= 0){
            return "Amount should be more than zero";
        }
        MerchantStock merchantStock = getStock(productId, merchantId);
        if (merchantStock == null) {
            return "Stock not found";
        }
        merchantStock.setStock(merchantStock.getStock() + amount);
        return "Stock Added";
    }

    public ArrayList<MerchantStock> getMerchantStocks(String merchantId){
        ArrayList<MerchantStock> result = new ArrayList<>();
        for (MerchantStock merchantStock : merchantStocks){
            if (merchantStock.getMerchantId().equals(merchantId)){
                result.add(merchantStock);
            }
        }
        return result;
    }

}