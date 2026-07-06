package com.medicinesystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Adding sample data for the creative dashboard
        model.addAttribute("welcomeMessage", "Welcome back, Dr. Smith!");
        model.addAttribute("fullName", "Dr. John Smith");
        model.addAttribute("role", "ADMIN");
        model.addAttribute("totalMedicines", 156);
        model.addAttribute("totalOrders", 42);
        model.addAttribute("lowStockMedicines", 8);
        model.addAttribute("totalUsers", 12);

        return "dashboard";
    }
}