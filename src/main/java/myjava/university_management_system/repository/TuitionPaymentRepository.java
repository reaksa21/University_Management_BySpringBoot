package myjava.university_management_system.repository;

import myjava.university_management_system.model.finance.TuitionPayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TuitionPaymentRepository extends JpaRepository<TuitionPayment, Long> {
}