package com.example.demott.productcontroller;

import com.example.demott.productservice.productservice;
import com.example.demott.protuctmodel.productmodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class productcontroller {
    @Autowired
    private productservice ps;

    @GetMapping("/get")
    public List<productmodel> getproductmodel()
    {
        return ps.productmodel();
    }
    @PostMapping("/add")
    public productmodel addProduct(@RequestBody productmodel p)
    {
        return ps.addProduct(p);
    }
    @PutMapping("/update/{id}")
    public productmodel updateproductmodel(@RequestBody productmodel p,@PathVariable Long id)
    {
        return ps.updateproductmodel(p,id);
    }
}
