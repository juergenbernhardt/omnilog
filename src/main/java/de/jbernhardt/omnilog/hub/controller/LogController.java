package de.jbernhardt.omnilog.hub.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import de.jbernhardt.omnilog.hub.service.LogEntryService;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class LogController {
    
    private LogEntryService service;

        @GetMapping("/getList")
    public String update(Model model) {
        model.addAttribute("results", service.getList());
        return "fragments :: search-results";
    }

}
