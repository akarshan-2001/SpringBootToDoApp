package com.example.demo.SpringRest.ToDoSpringApplication;

import com.example.demo.SpringRest.ToDoSpringApplication.ToDoVO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepositry extends JpaRepository<ToDoVO, Long> {

}
