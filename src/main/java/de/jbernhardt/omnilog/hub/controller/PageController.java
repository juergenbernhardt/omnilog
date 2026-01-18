package de.jbernhardt.omnilog.hub.controller;

import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String getIndex(Model model) {
        return getTopicPage(model);
    }

    @GetMapping("/topic")
    public String getTopicPage(Model model) {
        model.addAttribute("title", "Topics");
        model.addAttribute("content", "topic");
        return "layout";
    }

    @PostMapping("/update")
    public String update(Model model) {
        model.addAttribute("message", "Aktualisiert um " + LocalTime.now());
        return "fragments :: message";
    }
}
