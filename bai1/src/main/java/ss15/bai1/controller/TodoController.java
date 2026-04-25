package ss15.bai1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ss15.bai1.model.Todo;
import ss15.bai1.repository.TodoRepository;

@Controller
@RequiredArgsConstructor
public class TodoController {
    private final TodoRepository todoRepository;

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("Todos",todoRepository.findAll());
        model.addAttribute("Todo",new Todo());
        return "home";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("todo") Todo todo,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "home";
        }

        todoRepository.save(todo);
        return "redirect:/";
    }
}
