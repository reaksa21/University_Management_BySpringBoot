package myjava.university_management_system.controller;

import myjava.university_management_system.dto.DashboardSummary;
import myjava.university_management_system.security.CustomUserDetails;
import myjava.university_management_system.service.DashboardService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping({"/", "/dashboard"})
    public String index(@AuthenticationPrincipal CustomUserDetails currentUser, Model model) {
        boolean isAdmin = currentUser != null && "ADMIN".equals(currentUser.getRoleCode());
        DashboardSummary summary = dashboardService.loadSummary(isAdmin);

        model.addAttribute("summary", summary);
        model.addAttribute("currentUser", currentUser);
        return "dashboard/index";
    }
}
