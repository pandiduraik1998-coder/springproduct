package com.example.demott.productservice;

import com.example.demott.producttrepository.productrepository;
import com.example.demott.protuctmodel.productmodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class productservice {


   // public productmodel updateproductmodel;
    @Autowired
    private productrepository pr;

    public List<productmodel> productmodel() {
        return pr.findAll();
    }

    public productmodel addProduct(productmodel p) {
        return pr.save(p);
    }

    public productmodel updateproductmodel(productmodel p, Long id) {
        Optional<productmodel> pp = pr.findById(id);
        if (pp.isPresent()) {
            productmodel pma = pp.get();
            pma.setProductName(p.getProductName());
            pma.setProductDescription(p.getProductDescription());
            pma.setProductImageUrl(p.getProductImageUrl());
            pma.setPrice(p.getPrice());
            pma.setProductExpiryDate(p.getProductExpiryDate());
            return pr.save(pma);
        }
        else {
            return null;
        }

    }
}
