package com.example.demo.SpringRest.ToDoSpringApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.logging.Logger;

@Component
public class ToDoService {

    @Autowired
    public ToDoRepositry toDoRepositry;

    public ToDoVO createToDo (ToDoVO toDoVO){
        System.out.printf("Item added : %s%n", toDoVO.getTittle());
        return toDoRepositry.save(toDoVO);
    }

    public ToDoVO getToDoById(Long id){
        System.out.printf("Item getting : %s%n", id);
        return toDoRepositry.findById(id).orElseThrow(() -> new RuntimeException("Not found in h2 DB"));
    }

    public List<ToDoVO> getAllToDo(){
        return toDoRepositry.findAll();
    }

    public String deleteById(long id){
        toDoRepositry.deleteById(id);
        return "Deleted";
    }
    public List<ToDoVO> findByIsCompelete(boolean isComplete) {
        return toDoRepositry.findByIsCompelete(isComplete);
    }

    public List<ToDoVO> getToDosByEmail(String email) {
        // Spring runs the @Query above with this email value
        return toDoRepositry.findTodosByEmail(email);
    }



}
