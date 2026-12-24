package com.example.demo.SpringRest.ToDoSpringApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@ComponentScan
@RequestMapping("api/v1/my-todo")
public class ToDoController {

    @Autowired
    private ToDoService toDoService;

    @PostMapping("test")
    public String testTodo(ToDoVO toDoVO){
        return "Im alive";
    }

    // api/v1/my-todo/create
    @PostMapping("create")
    public ResponseEntity<ToDoVO> createToDo(@Valid @RequestBody ToDoVO toDoVO){
        return new ResponseEntity<>(toDoService.createToDo(toDoVO),  HttpStatus.CREATED);


    }

    @GetMapping("get-by-id/{id}")
    public ResponseEntity<ToDoVO> getToDoById(@PathVariable("id") Long id){
        try{
            return ResponseEntity.ok(toDoService.getToDoById(id));
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("get-all")
    public ResponseEntity<List<ToDoVO>> getAllToDo(){
        try{
            return ResponseEntity.ok(toDoService.getAllToDo());
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("delete-by-id/{id}")
    public ResponseEntity<String> deleteToDoById(@PathVariable("id") Long id){
        return ResponseEntity.ok(toDoService.deleteById(id));
    }

    // api/v1/my-todo/update-by-id/{id}
    @PutMapping("update-by-id/{id}")
    public ResponseEntity<ToDoVO> updateToDoById(
            @PathVariable("id") Long id,
            @Valid @RequestBody ToDoVO toDoVO){
        try{
            return ResponseEntity.ok(toDoService.updateToDo(id, toDoVO));
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("get-by-status/{status}")
    public ResponseEntity<List<ToDoVO>> getToDoById(@PathVariable("status") boolean status){
        try{
            return ResponseEntity.ok(toDoService.findByIsComplete(status));
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("get-by-mail/{email}")
    public ResponseEntity<List<ToDoVO>> getToDoById(@PathVariable("email") String email){
        try{
            return ResponseEntity.ok(toDoService.getToDosByEmail(email));
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
}
