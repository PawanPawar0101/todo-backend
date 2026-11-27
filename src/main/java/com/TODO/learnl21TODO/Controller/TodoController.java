package com.TODO.learnl21TODO.Controller;

import com.TODO.learnl21TODO.Entity.Todo;
import com.TODO.learnl21TODO.Service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/todos")
public class TodoController{
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }
    @PostMapping
    public Todo createTodo( @RequestBody Todo todo){
        return todoService.createTodo(todo);
    }
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodo(){
        return ResponseEntity.ok(todoService.getAllTodo());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id){
        return ResponseEntity.ok(todoService.getTodoById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodoById(@PathVariable Long id,@RequestBody Todo updatedTodo){
        return ResponseEntity.ok(todoService.updateTodo(id,updatedTodo));
    }
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Todo> markAsCompleted(@PathVariable Long id){
        return ResponseEntity.ok(todoService.markAsCompleted(id));
    }
    @PatchMapping("/{id}/trash")
    public ResponseEntity<Todo> trashTodo(@PathVariable Long id){
        return ResponseEntity.ok(todoService.trashTodo(id));
    }
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Todo> deletedTodo(@PathVariable Long id){
        return  ResponseEntity.ok(todoService.deleteTodo(id));
    }
    @DeleteMapping("/{id}/permanent")
    public void hardDeleteTodo(@PathVariable Long id){
        todoService.hardDelete(id);
        System.out.println("this data is permenently deleted");
    }

}
