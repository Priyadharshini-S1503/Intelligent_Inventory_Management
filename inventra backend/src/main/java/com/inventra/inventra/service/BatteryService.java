package com.inventra.inventra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventra.inventra.model.Battery;
import com.inventra.inventra.repository.BatteryRepository;

@Service
public class BatteryService {

    @Autowired
    BatteryRepository repo;

    public String add(Battery b){

        if(repo.findBySku(b.getSku()).isPresent())
            return "Duplicate SKU";

        repo.save(b);

        return "Added";
    }

    public List<Battery> getAll(){
        return repo.findAll();
    }

    public String stockIn(Long id,int q){

        Battery b=repo.findById(id).orElse(null);

        if(b==null) return "Not Found";

        b.setStock(b.getStock()+q);

        repo.save(b);

        return "Updated";
    }
}