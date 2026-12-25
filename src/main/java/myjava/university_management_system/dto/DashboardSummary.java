package myjava.university_management_system.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record DashboardSummary(
        String universityName,
        String universityShortName,
        String currentAcademicYear,
        String currentSemester,
        long activeStudents,
        long activeTeachers,
        long activeEmployees,
        long activeParents,
        long activeDepartments,
        long activePrograms,
        long activeUsers,
        BigDecimal tuitionCollected,
        BigDecimal tuitionPending,
        long overdueInvoices,
        List<RecentUserRow> recentUsers
) {
    public record RecentUserRow(
            String username,
            String fullName,
            String roleName,
            boolean active,
            LocalDateTime lastLoginAt
    ) {
    }
}
