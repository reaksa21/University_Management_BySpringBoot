package myjava.university_management_system.repository;

import myjava.university_management_system.model.finance.TuitionInvoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TuitionInvoiceRepository extends JpaRepository<TuitionInvoice, Long> {
}