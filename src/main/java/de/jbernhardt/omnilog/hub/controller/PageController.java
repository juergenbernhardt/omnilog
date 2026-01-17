package de.jbernhardt.omnilog.hub.controller;

import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PageController {
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("message", "Hallo HTMX");
        return "index";
    }

    @PostMapping("/update")
    public String update(Model model) {
        model.addAttribute("message", "Aktualisiert um " + LocalTime.now());
        return "fragments :: message";
    }
}
