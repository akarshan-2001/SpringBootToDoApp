package com.example.demo.SpringRest.dependencyInjectionWithSpring;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class TempUserController {
    public TempUserService tempUserService;

    TempUserController(TempUserService tempUserService) {
        this.tempUserService = tempUserService;
        System.out.println("TempUserController  object created in IOC");
    }
}
