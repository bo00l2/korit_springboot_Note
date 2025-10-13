package com.example.todolist.web;

import com.example.todolist.dto.TodoUpdateRecord;
import org.springframework.web.bind.annotation.*;

@RestController
public class TodoController {

    @PatchMapping("/api/todos/{id}")
    public TodoUpdateRecord updateTodo(@PathVariable String id, @RequestParam String content) {

    }

    @DeleteMapping("/api/todos/completed")
    public TodoUpdateRecord deleteTodo(@RequestParam String content) {
        return new TodoUpdateRecord(content);
    }
}
