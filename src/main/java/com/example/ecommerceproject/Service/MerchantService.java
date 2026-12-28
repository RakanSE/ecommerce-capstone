package com.example.ecommerceproject.Service;

import com.example.ecommerceproject.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    ArrayList<Merchant> merchants = new ArrayList<>();

    public ArrayList<Merchant> getAllMerchant(){
        return merchants;
    }

    public void addMerchant(Merchant merchant){
        merchants.add(merchant);
    }

    public boolean updateMerchant(String id, Merchant merchant ){
        for (int i = 0; i < merchants.size(); i++){
            if (merchants.get(i).getId().equals(id)){
                merchants.set(i, merchant);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchant(String id){
        for (int i = 0; i < merchants.size(); i++){
            if (merchants.get(i).getId().equals(id)){
                merchants.remove(i);
                return true;
            }
        }
        return false;
    }

    public Merchant getMerchantById(String id){
        for (Merchant merchant : merchants){
            if (merchant.getId().equals(id)){
                return merchant;
            }
        }
        return null;
    }

}