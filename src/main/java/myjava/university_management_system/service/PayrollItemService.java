package myjava.university_management_system.service;

import myjava.university_management_system.dto.payroll.PayrollItemDto;

import java.util.List;

public interface PayrollItemService {
    List<PayrollItemDto> findAll();
    List<PayrollItemDto> findByRun(Long payrollRunId);
    PayrollItemDto create(PayrollItemDto dto);
    void delete(Long id);
}