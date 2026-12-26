package myjava.university_management_system.repository;

import myjava.university_management_system.model.payroll.PayrollItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollItemRepository extends JpaRepository<PayrollItem, Long> {
    List<PayrollItem> findAllByOrderByPayrollItemIdDesc();
    List<PayrollItem> findByPayrollRunIdOrderByPayrollItemIdAsc(Long payrollRunId);
}