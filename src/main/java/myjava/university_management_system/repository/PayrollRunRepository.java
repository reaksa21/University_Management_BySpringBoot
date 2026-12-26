package myjava.university_management_system.repository;

import myjava.university_management_system.model.payroll.PayrollRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRunRepository extends JpaRepository<PayrollRun, Long> {
    List<PayrollRun> findAllByOrderByPayrollRunIdDesc();
}