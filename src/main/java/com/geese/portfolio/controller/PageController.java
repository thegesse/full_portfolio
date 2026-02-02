package com.geese.portfolio.controller;


import com.geese.portfolio.model.Command;
import com.geese.portfolio.service.CommandService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/terminal")
@CrossOrigin
public class PageController {
    private final CommandService commandService;

    public PageController(CommandService commandService) {
        this.commandService = commandService;
    }

    @GetMapping("/execute")
    public Command execute(@RequestParam String cmd) {
        return commandService.execute(cmd);
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/projects")
    public String projects() {
        return "projects";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

}
