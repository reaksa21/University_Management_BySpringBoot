package myjava.university_management_system.service;

import myjava.university_management_system.dto.DashboardSummary;

public interface DashboardService {
    DashboardSummary loadSummary(boolean includeRecentUsers);
}
