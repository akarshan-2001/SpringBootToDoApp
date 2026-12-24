package com.example.demo.SpringRest.dependencyInjectionWithoutSpring;

public class TempUserService1 {

    final TempUserRepo1 tempUserRepo1;

    TempUserService1(TempUserRepo1 tempUserRepo1) {
        this.tempUserRepo1 = tempUserRepo1;
    }
}
