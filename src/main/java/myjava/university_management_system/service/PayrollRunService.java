package myjava.university_management_system.service;

import myjava.university_management_system.dto.payroll.PayrollRunDto;

import java.util.List;

public interface PayrollRunService {
    List<PayrollRunDto> findAll();
    PayrollRunDto create(PayrollRunDto dto);
    PayrollRunDto updateStatus(Long id, String status);
    void delete(Long id);
}