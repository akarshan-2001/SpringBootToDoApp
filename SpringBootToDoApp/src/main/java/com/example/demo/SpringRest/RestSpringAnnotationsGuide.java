package com.example.demo.SpringRest;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

// @RestController - Marks the class as a REST API controller.
// Combines @Controller and @ResponseBody.
// Returns data directly as the HTTP response instead of a view.
@RestController

// @RequestMapping - Defines the common base URL for all APIs in this class.
@RequestMapping("/api/to-do")
public class RestSpringAnnotationsGuide {

    // ==================== GET ====================

    // @GetMapping - Used to retrieve/read data.
    // URL: http://localhost:8080/api/to-do/get-name
    @GetMapping("/get-name")
    public String getName() {
        return "AKARSHAN";
    }


    // @PathVariable - Extracts a value from the URL path.
    // URL: http://localhost:8080/api/to-do/get-name/788
    @GetMapping("/get-name/{id}")
    public String getNamePath(@PathVariable String id) {
        return "AKARSHAN " + id;
    }


    // @RequestParam - Extracts query parameters from the URL.
    // Request parameters are required by default.
    // URL: http://localhost:8080/api/to-do/get-name-request-param?id=1234
    @GetMapping("/get-name-request-param")
    public String getNameRequest(@RequestParam String id) {
        return "AKARSHAN " + id;
    }


    // @RequestParam with multiple parameters.
    // '?' separates the URL and query parameters.
    // '&' separates multiple query parameters.
    // URL: http://localhost:8080/api/to-do/get-name-request-param-two-param?EmpId=1234&Age=24
    @GetMapping("/get-name-request-param-two-param")
    public String getNameRequestTwoParam(
            @RequestParam String EmpId,
            @RequestParam String Age) {
        return "AKARSHAN " + EmpId + " " + Age;
    }


    // @RequestParam with a different parameter name.
    // Maps the URL parameter 'EmpId' to the Java variable 'id'.
    // URL: http://localhost:8080/api/to-do/get-name-request-param-diff-param-name?EmpId=1234
    @GetMapping("/get-name-request-param-diff-param-name")
    public String getNameRequestParamDifferent(
            @RequestParam("EmpId") String id) {
        return "AKARSHAN " + id;
    }


    // @RequestParam with an optional parameter.
    // required = false allows the parameter to be omitted.
    // URL: http://localhost:8080/api/to-do/get-name-optional
    @GetMapping("/get-name-optional")
    public String getNameOptional(
            @RequestParam(required = false) String id) {
        return "AKARSHAN " + id;
    }


    // @RequestParam with a default value.
    // Uses the default value if the parameter is missing or empty.
    // URL: http://localhost:8080/api/to-do/get-name-default
    @GetMapping("/get-name-default")
    public String getNameDefault(
            @RequestParam(defaultValue = "1234") String id) {
        return "AKARSHAN " + id;
    }


    // ==================== POST ====================

    // @PostMapping - Used to create new data.
    // @RequestBody - Reads data from the HTTP request body.
    // Can convert JSON into a Java object or receive raw text as String.
    // URL: http://localhost:8080/api/to-do/add-to-do
    // Body: {"task": "Learn Spring Boot"}
    @PostMapping("/add-to-do")
    public String addToDo(@RequestBody String body) {
        return body;
    }


    // ==================== PUT ====================

    // @PutMapping - Typically used to replace an entire existing resource.
    // @PathVariable identifies the resource.
    // @RequestBody contains the replacement data.
    // URL: http://localhost:8080/api/to-do/update-to-do/1234
    // Body: {"task": "Learn Java", "status": "Completed"}
    @PutMapping("/update-to-do/{id}")
    public String updateToDo(
            @PathVariable String id,
            @RequestBody String body) {
        return "Updated ID: " + id + " Data: " + body;
    }


    // ==================== PATCH ====================

    // @PatchMapping - Used to partially update an existing resource.
    // Unlike PUT, PATCH updates only the specified fields.
    // URL: http://localhost:8080/api/to-do/patch-to-do/1234
    // Body: {"status": "Completed"}
    @PatchMapping("/patch-to-do/{id}")
    public String patchToDo(
            @PathVariable String id,
            @RequestBody String body) {
        return "Patched ID: " + id + " Data: " + body;
    }


    // ==================== DELETE ====================

    // @DeleteMapping - Used to delete an existing resource.
    // @PathVariable identifies the resource to be deleted.
    // URL: http://localhost:8080/api/to-do/delete-to-do/1234
    @DeleteMapping("/delete-to-do/{id}")
    public String deleteToDo(@PathVariable String id) {
        return "Deleted ID: " + id;
    }

}