package myjava.university_management_system.repository;

import java.util.List;
import myjava.university_management_system.model.academic.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShiftRepository extends JpaRepository<Shift, Long> {
    List<Shift> findByActiveTrueOrderByShiftIdAsc();
}