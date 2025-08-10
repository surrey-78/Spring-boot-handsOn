package com.example.fitness.controller;

import com.example.fitness.model.Report;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReportController {

    @PostMapping("/generate-report")
    public String generateReport(@ModelAttribute Report report, Model model) {
        model.addAttribute("report", report);
        return "report";  
    }
}
