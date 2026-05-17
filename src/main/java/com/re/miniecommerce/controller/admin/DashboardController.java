package com.re.miniecommerce.controller.admin;

import com.re.miniecommerce.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/dashboard")
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalRevenue", dashboardService.totalRevenue());
        model.addAttribute("topProducts", dashboardService.topSellingProducts());
        return "admin/dashboard";
    }
}

