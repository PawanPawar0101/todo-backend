package com.TODO.learnl21TODO.Controller;

import com.TODO.learnl21TODO.Entity.Priority;
import com.TODO.learnl21TODO.Entity.Todo;
import com.TODO.learnl21TODO.Service.TodoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/todos")
public class TodoViewController {

    private final TodoService todoService;

    public TodoViewController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public String viewTodos(
            @RequestParam(defaultValue = "active") String tab,
            Model model
    ) {
        List<Todo> all = todoService.getAllTodo();

        List<Todo> active = all.stream()
                .filter(t -> !t.isTrashed() && !t.isDeleted())
                .toList();

        List<Todo> trashed = all.stream()
                .filter(t -> t.isTrashed() && !t.isDeleted())
                .toList();

        List<Todo> deleted = all.stream()
                .filter(Todo::isDeleted)
                .toList();

        List<Todo> visibleTodos = switch (tab) {
            case "trashed" -> trashed;
            case "deleted" -> deleted;
            default -> active;
        };

        model.addAttribute("activeTab", tab);
        model.addAttribute("todos", visibleTodos);
        model.addAttribute("activeCount", active.size());
        model.addAttribute("trashedCount", trashed.size());
        model.addAttribute("deletedCount", deleted.size());

        return "todos";
    }

    @PostMapping
    public String createTodo(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam(defaultValue = "MEDIUM") Priority priority,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime deadline
    ) {
        Todo todo = new Todo();
        todo.setTitle(title);
        todo.setDescription(description != null && !description.isBlank() ? description : null);
        todo.setPriority(priority);
        todo.setDeadline(deadline);
        todo.setCompleted(false);
        todo.setTrashed(false);
        todo.setDeleted(false);

        todoService.createTodo(todo);
        return "redirect:/todos?tab=active";
    }

    @PostMapping("/{id}/complete")
    public String completeTodo(@PathVariable Long id, @RequestParam(defaultValue = "active") String tab) {
        todoService.markAsCompleted(id);
        return "redirect:/todos?tab=" + tab;
    }

    @PostMapping("/{id}/trash")
    public String trashTodo(@PathVariable Long id, @RequestParam(defaultValue = "active") String tab) {
        todoService.trashTodo(id);
        return "redirect:/todos?tab=" + tab;
    }

    @PostMapping("/{id}/delete")
    public String softDeleteTodo(@PathVariable Long id, @RequestParam(defaultValue = "active") String tab) {
        todoService.deleteTodo(id);
        return "redirect:/todos?tab=" + tab;
    }

    @PostMapping("/{id}/restore")
    public String restoreTodo(@PathVariable Long id, @RequestParam(defaultValue = "trashed") String tab) {
        Todo existing = todoService.getTodoById(id);
        existing.setTrashed(false);
        existing.setDeleted(false);
        todoService.updateTodo(id, existing);
        return "redirect:/todos?tab=" + tab;
    }

    @PostMapping("/{id}/permanent")
    public String permanentDeleteTodo(@PathVariable Long id, @RequestParam(defaultValue = "deleted") String tab) {
        todoService.hardDelete(id);
        return "redirect:/todos?tab=" + tab;
    }

    @PostMapping("/bulk")
    public String bulkAction(
            @RequestParam(name = "ids", required = false) List<Long> ids,
            @RequestParam String action,
            @RequestParam(defaultValue = "active") String tab
    ) {
        if (ids != null && !ids.isEmpty()) {
            for (Long id : ids) {
                switch (action) {
                    case "complete" -> todoService.markAsCompleted(id);
                    case "trash" -> todoService.trashTodo(id);
                    case "delete" -> todoService.deleteTodo(id);
                    case "restore" -> {
                        Todo existing = todoService.getTodoById(id);
                        existing.setTrashed(false);
                        existing.setDeleted(false);
                        todoService.updateTodo(id, existing);
                    }
                    case "permanent" -> todoService.hardDelete(id);
                }
            }
        }
        return "redirect:/todos?tab=" + tab;
    }
}