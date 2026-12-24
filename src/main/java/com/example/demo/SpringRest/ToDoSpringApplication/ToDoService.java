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

    public ToDoVO updateToDo(Long id, ToDoVO toDoVO){
        ToDoVO existing = getToDoById(id);
        existing.setTittle(toDoVO.getTittle());
        existing.setComplete(toDoVO.isComplete());
        existing.setCreatedDate(toDoVO.getCreatedDate());
        existing.setEmail(toDoVO.getEmail());
        existing.setPriority(toDoVO.getPriority());
        System.out.printf("Item updated : %s%n", id);
        return toDoRepositry.save(existing);
    }
    public List<ToDoVO> findByIsComplete(boolean isComplete) {
        return toDoRepositry.findByIsComplete(isComplete);
    }

    public List<ToDoVO> getToDosByEmail(String email) {
        // Spring runs the @Query above with this email value
        return toDoRepositry.findTodosByEmail(email);
    }



}
