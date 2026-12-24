package com.example.demo.SpringRest.dependencyInjectionWithoutSpring;

public class TempUserClient1 {

    public static void main(String[] args) {
        TempUserRepo1 tempUserRepo1 = new TempUserRepo1();
        TempUserService1 tempUserService1 = new TempUserService1(tempUserRepo1);
        TempUserContoller1 tempUserContoller1 = new TempUserContoller1(tempUserService1);


        // to create an object of controller we need to create all its object and nested objects
        // this is taken care by spring annotations
    }
}
