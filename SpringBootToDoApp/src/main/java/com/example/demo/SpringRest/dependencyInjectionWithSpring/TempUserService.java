package com.example.demo.SpringRest.dependencyInjectionWithSpring;

import org.springframework.stereotype.Service;

@Service
public class TempUserService {
    public TempUserRepo tempUserRepo;

    public TempUserService(TempUserRepo tempUserRepo) {
        this.tempUserRepo = tempUserRepo;
        System.out.println("TempUserService object created in IOC");
    }
}
