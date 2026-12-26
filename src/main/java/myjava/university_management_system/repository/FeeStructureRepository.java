package myjava.university_management_system.repository;

import myjava.university_management_system.model.finance.FeeStructure;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeStructureRepository extends JpaRepository<FeeStructure, Long> {
}