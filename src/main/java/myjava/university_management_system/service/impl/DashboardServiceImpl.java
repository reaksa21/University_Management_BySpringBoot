package myjava.university_management_system.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.math.BigDecimal;
import java.util.List;
import myjava.university_management_system.dto.DashboardSummary;
import myjava.university_management_system.dto.DashboardSummary.RecentUserRow;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.enums.StudentStatus;
import myjava.university_management_system.model.auth.User;
import myjava.university_management_system.service.DashboardService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public DashboardSummary loadSummary(boolean includeRecentUsers) {
        String universityName = "University Management System";
        String shortName = "UMS";
        String academicYear = "Not set";
        String semester = "Not set";

        @SuppressWarnings("unchecked")
        List<Object[]> settingsRows = em.createNativeQuery("""
                SELECT s.university_name, s.university_short_name, ay.year_code, sem.semester_name
                FROM dbo.university_settings s
                LEFT JOIN dbo.academic_years ay ON ay.academic_year_id = s.current_academic_year_id
                LEFT JOIN dbo.semesters sem ON sem.semester_id = s.current_semester_id
                WHERE s.setting_id = 1
                """).getResultList();

        if (!settingsRows.isEmpty()) {
            Object[] row = settingsRows.get(0);
            if (row[0] != null) universityName = row[0].toString();
            if (row[1] != null) shortName = row[1].toString();
            if (row[2] != null) academicYear = row[2].toString();
            if (row[3] != null) semester = row[3].toString();
        }

        long activeStudents = em.createQuery(
                "SELECT COUNT(s) FROM Student s WHERE s.status = :status", Long.class)
                .setParameter("status", StudentStatus.ACTIVE)
                .getSingleResult();

        long activeTeachers = em.createQuery(
                "SELECT COUNT(t) FROM Teacher t WHERE t.status = :status", Long.class)
                .setParameter("status", EmployeeStatus.ACTIVE)
                .getSingleResult();

        long activeEmployees = em.createQuery(
                "SELECT COUNT(e) FROM Employee e WHERE e.status = :status", Long.class)
                .setParameter("status", EmployeeStatus.ACTIVE)
                .getSingleResult();

        long activeParents = em.createQuery(
                "SELECT COUNT(p) FROM Parent p WHERE p.status = 'ACTIVE'", Long.class)
                .getSingleResult();

        long activeDepartments = em.createQuery(
                "SELECT COUNT(d) FROM Department d WHERE d.active = true", Long.class)
                .getSingleResult();

        long activePrograms = em.createQuery(
                "SELECT COUNT(p) FROM Program p WHERE p.active = true", Long.class)
                .getSingleResult();

        long activeUsers = em.createQuery(
                "SELECT COUNT(u) FROM User u WHERE u.active = true", Long.class)
                .getSingleResult();

        BigDecimal tuitionCollected = BigDecimal.ZERO;
        BigDecimal tuitionPending = BigDecimal.ZERO;
        long overdueInvoices = 0L;

        @SuppressWarnings("unchecked")
        List<Object[]> financeRows = em.createNativeQuery("""
                SELECT
                    COALESCE(SUM(paid_amount), 0),
                    COALESCE(SUM(CASE WHEN effective_status IN ('UNPAID', 'PARTIAL', 'OVERDUE')
                                      THEN remaining_balance ELSE 0 END), 0),
                    COALESCE(SUM(CASE WHEN effective_status = 'OVERDUE' THEN 1 ELSE 0 END), 0)
                FROM dbo.vw_tuition_invoice_balances
                WHERE effective_status <> 'VOID'
                """).getResultList();

        if (!financeRows.isEmpty()) {
            Object[] fin = financeRows.get(0);
            tuitionCollected = toBigDecimal(fin[0]);
            tuitionPending = toBigDecimal(fin[1]);
            overdueInvoices = toLong(fin[2]);
        }

        List<RecentUserRow> recentUsers = List.of();
        if (includeRecentUsers) {
            recentUsers = em.createQuery(
                    "SELECT u FROM User u JOIN FETCH u.role ORDER BY u.userId DESC", User.class)
                    .setMaxResults(5)
                    .getResultList()
                    .stream()
                    .map(u -> new RecentUserRow(
                            u.getUsername(),
                            u.getFullName(),
                            u.getRole().getRoleName(),
                            u.isActive(),
                            u.getLastLoginAt()))
                    .toList();
        }

        return new DashboardSummary(
                universityName, shortName, academicYear, semester,
                activeStudents, activeTeachers, activeEmployees, activeParents,
                activeDepartments, activePrograms, activeUsers,
                tuitionCollected, tuitionPending, overdueInvoices,
                recentUsers
        );
    }

    private BigDecimal toBigDecimal(Object value) {
        if (value instanceof BigDecimal bd) return bd;
        if (value instanceof Number num) return BigDecimal.valueOf(num.doubleValue());
        return BigDecimal.ZERO;
    }

    private long toLong(Object value) {
        if (value instanceof Number num) return num.longValue();
        return 0L;
    }
}
