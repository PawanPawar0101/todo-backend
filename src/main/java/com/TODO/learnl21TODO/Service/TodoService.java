package com.TODO.learnl21TODO.Service;

import com.TODO.learnl21TODO.Entity.Todo;
import com.TODO.learnl21TODO.Repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    public Todo createTodo(Todo todo){
        todo.setCompleted(false);
        todo.setDeleted(false);
        todo.setTrashed(false);
        return todoRepository.save(todo);
    }
    public Todo getTodoById(Long id){
        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
    }
    public List<Todo> getAllTodo(){
        List<Todo> todoList = todoRepository.findAll();
        if (todoList.isEmpty()){
            System.out.println("no todos are found");
        }
        return todoList;
    }
    public Todo markAsCompleted(Long id){
        Todo todo = getTodoById(id);
        todo.setCompleted(true);
        return todoRepository.save(todo);
    }
    public Todo trashTodo(Long id){
        Todo todo = getTodoById(id);
        if (todo.isDeleted()) {
            throw new IllegalStateException("Cannot trash a deleted todo with id: " + id);
        }
        todo.setTrashed(true);
        return todoRepository.save(todo);
    }
    public Todo deleteTodo(Long id){
        Todo todo = getTodoById(id);
        if (todo.isDeleted()) {
            throw new IllegalStateException("Todo is already deleted with id:  " + id);
        }
        todo.setDeleted(true);
        return todoRepository.save(todo);
    }
    @Transactional
    public void hardDelete(Long id){
        Todo todo = getTodoById(id);
        todoRepository.delete(todo);
        System.out.println();
        System.out.println("Permanently deleted todo with id: " + id);
    }
    public Todo updateTodo(Long id, Todo updatedTodo){
       Todo existingTodo = getTodoById(id);
       if(existingTodo.isDeleted()){
           throw new IllegalStateException("Cannot update a deleted todo with id: "+ id);
       }
       if(updatedTodo.getTitle()!=null){
           existingTodo.setTitle(updatedTodo.getTitle());
       }
       if(updatedTodo.getDescription()!=null){
           existingTodo.setDescription(updatedTodo.getDescription());
       }
       if(updatedTodo.getDeadline()!=null){
           existingTodo.setDeadline(updatedTodo.getDeadline());
       }
       if(updatedTodo.getPriority()!=null){
           existingTodo.setPriority(updatedTodo.getPriority());
       }
       return todoRepository.save(existingTodo);

    }
}
