package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.ClassSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassScheduleRepository extends JpaRepository<ClassSchedule, Long> {

    List<ClassSchedule> findByCourseAssignmentIdOrderByDayOfWeekAscStartTimeAsc(Long courseAssignmentId);

    List<ClassSchedule> findByRoomIdOrderByDayOfWeekAscStartTimeAsc(Long roomId);
}