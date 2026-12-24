package com.example.demo.SpringRest.dependencyInjectionWithSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
@ComponentScan
public class TempUserClient
{

    @Autowired
    private TempUserController controller;

    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(TempUserClient.class);

        TempUserClient client = context.getBean(TempUserClient.class);

//        System.out.println(client.controller.sayHello());
    }
}
