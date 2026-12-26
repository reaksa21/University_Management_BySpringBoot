package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.people.LeaveRequestDto;
import myjava.university_management_system.model.people.LeaveRequest;
import myjava.university_management_system.repository.LeaveRequestRepository;
import myjava.university_management_system.service.LeaveRequestService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LeaveRequestServiceImpl implements LeaveRequestService {

    private final LeaveRequestRepository repository;

    public LeaveRequestServiceImpl(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveRequestDto> findAll() {
        return repository.findAllByOrderByLeaveRequestIdDesc().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public LeaveRequestDto create(LeaveRequestDto dto) {
        LeaveRequest entity = new LeaveRequest();
        entity.setEmployeeId(dto.getEmployeeId());
        entity.setLeaveType(dto.getLeaveType());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        long days = 1;
        if (dto.getStartDate() != null && dto.getEndDate() != null) {
            days = ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate()) + 1;
            if (days < 1) {
                throw new IllegalArgumentException("End date must be on or after start date.");
            }
        }
        entity.setTotalDays(dto.getTotalDays() != null ? dto.getTotalDays() : BigDecimal.valueOf(days));
        entity.setIsPaidLeave(dto.getIsPaidLeave() == null ? Boolean.TRUE : dto.getIsPaidLeave());
        entity.setReason(dto.getReason());
        entity.setStatus("PENDING");
        return toDto(repository.save(entity));
    }

    @Override
    public LeaveRequestDto review(Long id, String status, String reviewNote) {
        LeaveRequest entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Leave request not found: " + id));
        entity.setStatus(status);
        entity.setReviewNote(reviewNote);
        entity.setReviewedBy(1L);
        entity.setReviewedAt(LocalDateTime.now(ZoneOffset.UTC).withNano(0));
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private LeaveRequestDto toDto(LeaveRequest e) {
        LeaveRequestDto dto = new LeaveRequestDto();
        dto.setLeaveRequestId(e.getLeaveRequestId());
        dto.setEmployeeId(e.getEmployeeId());
        dto.setLeaveType(e.getLeaveType());
        dto.setStartDate(e.getStartDate());
        dto.setEndDate(e.getEndDate());
        dto.setTotalDays(e.getTotalDays());
        dto.setIsPaidLeave(e.getIsPaidLeave());
        dto.setReason(e.getReason());
        dto.setStatus(e.getStatus());
        dto.setReviewedBy(e.getReviewedBy());
        dto.setReviewNote(e.getReviewNote());
        return dto;
    }
}