package myjava.university_management_system.service;

import myjava.university_management_system.dto.people.LeaveRequestDto;

import java.util.List;

public interface LeaveRequestService {
    List<LeaveRequestDto> findAll();
    LeaveRequestDto create(LeaveRequestDto dto);
    LeaveRequestDto review(Long id, String status, String reviewNote);
    void delete(Long id);
}