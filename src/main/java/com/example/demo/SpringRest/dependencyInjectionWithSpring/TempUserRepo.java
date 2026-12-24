package com.example.demo.SpringRest.dependencyInjectionWithSpring;

import org.springframework.stereotype.Component;

@Component
public class TempUserRepo {

    TempUserRepo(){
        // base 1st object
        System.out.println("TempUserRepo object created in IOC");
    }
}
