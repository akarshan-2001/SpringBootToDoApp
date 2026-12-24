package com.test.pack;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestRestContorllerAnotherPackage {

    @GetMapping("/test-pack")
    public String test(){
        return "test";
    }
}
