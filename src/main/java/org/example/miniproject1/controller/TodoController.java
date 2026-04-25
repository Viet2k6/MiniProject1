package org.example.miniproject1.controller;

import jakarta.validation.Valid;
import org.example.miniproject1.model.Todo;
import org.example.miniproject1.repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class TodoController {

    private final TodoRepository todoRepository;
    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Todo> list = todoRepository.findAll();
        model.addAttribute("todos", list);
        model.addAttribute("todo", new Todo());
        return "todo";
    }


    @PostMapping("/add")
    public String addTodo(@Valid @ModelAttribute("todo") Todo todo, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "todo";
        }

        todoRepository.save(todo);
        return "redirect:/";
    }
}
