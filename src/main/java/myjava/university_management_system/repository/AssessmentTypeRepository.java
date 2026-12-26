package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.AssessmentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssessmentTypeRepository extends JpaRepository<AssessmentType, Long> {

    List<AssessmentType> findAllByOrderBySortOrderAscTypeCodeAsc();

    List<AssessmentType> findByActiveTrueOrderBySortOrderAscTypeCodeAsc();

    boolean existsByTypeCodeIgnoreCase(String typeCode);
}