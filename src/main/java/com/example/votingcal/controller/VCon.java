package com.example.votingcal.controller;

import com.example.votingcal.service.Vservice;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class VCon {
    @Autowired
    private Vservice ser;

    @Post("/add")

}
