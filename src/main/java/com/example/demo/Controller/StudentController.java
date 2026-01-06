package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
@Controller
public class StudentController {

	@GetMapping("/start")
    public String redirectToStudent() {
        return "redirect:/student";
    }

    @GetMapping("/student")
    public String studentPage() {
        return "student";
    }
}