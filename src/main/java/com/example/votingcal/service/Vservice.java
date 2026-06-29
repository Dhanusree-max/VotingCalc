package com.example.votingcal.service;

import com.example.votingcal.Entity.Ventity;
import com.example.votingcal.repo.VRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Vservice {

    @Autowired
    private VRepo repo;
    public Ventity storeData(Ventity v)
    {
        if(v.getAge()>=18){
            v.setEligible(true);
        }
        return repo.save(v);
    }
}
