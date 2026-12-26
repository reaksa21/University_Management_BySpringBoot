package myjava.university_management_system.repository;

import myjava.university_management_system.model.people.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findAllByOrderByLeaveRequestIdDesc();
    List<LeaveRequest> findByEmployeeIdOrderByLeaveRequestIdDesc(Long employeeId);
}