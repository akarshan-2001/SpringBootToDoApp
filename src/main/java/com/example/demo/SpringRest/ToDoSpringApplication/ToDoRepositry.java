package com.example.demo.SpringRest.ToDoSpringApplication;

import com.example.demo.SpringRest.ToDoSpringApplication.ToDoVO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ToDoRepositry extends JpaRepository<ToDoVO, Long> {

    public List<ToDoVO> findByIsCompelete(boolean isComplete);

    // @Query tells Spring Data: do not guess SQL from the method name.
    @Query("SELECT t FROM ToDoVO t WHERE t.email = :email")
    List<ToDoVO> findTodosByEmail( String email);
}
