package myjava.university_management_system.repository;

import myjava.university_management_system.model.attendance.StudentAttendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface StudentAttendanceRepository extends JpaRepository<StudentAttendance, Long> {

    List<StudentAttendance> findByCourseAssignmentIdAndSessionDateOrderByEnrollmentIdAsc(Long courseAssignmentId, LocalDate sessionDate);

    List<StudentAttendance> findByCourseAssignmentIdOrderBySessionDateDescStudentAttendanceIdDesc(Long courseAssignmentId);

    List<StudentAttendance> findByEnrollmentIdOrderBySessionDateDesc(Long enrollmentId);

    List<StudentAttendance> findBySessionDateOrderByCourseAssignmentIdAscEnrollmentIdAsc(LocalDate sessionDate);
}