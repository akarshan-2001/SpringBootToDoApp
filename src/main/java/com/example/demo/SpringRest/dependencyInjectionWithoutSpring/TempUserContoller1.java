package com.example.demo.SpringRest.dependencyInjectionWithoutSpring;

public class TempUserContoller1 {

    final TempUserService1 tempUserService1;

    public TempUserContoller1(TempUserService1 tempUserService1) {
        this.tempUserService1 = tempUserService1;
    }
}
