package com.example.webapplicationdevelopment.Service;

import com.example.webapplicationdevelopment.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {


        private final ArrayList<Merchant> merchants = new ArrayList<>();

        // Return all merchants
        public ArrayList<Merchant> getMerchants() {
            return merchants;
        }

        // Add merchant and prevent duplicate IDs
        public boolean addMerchant(Merchant merchant) {

            for (Merchant m : merchants) {
                if (m.getId().equals(merchant.getId())) {
                    return false;
                }
            }

            merchants.add(merchant);
            return true;
        }

        // Update merchant name
        public boolean updateMerchant(String id, Merchant merchant) {

            for (Merchant m : merchants) {
                if (m.getId().equals(id)) {
                    m.setName(merchant.getName());
                    return true;
                }
            }

            return false;
        }

        // Delete merchant
        public boolean deleteMerchant(String id) {

            for (Merchant m : merchants) {
                if (m.getId().equals(id)) {
                    merchants.remove(m);
                    return true;
                }
            }

            return false;
        }
    }