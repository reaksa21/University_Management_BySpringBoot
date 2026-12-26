package myjava.university_management_system.service;

import myjava.university_management_system.dto.finance.TuitionPaymentDto;

import java.util.List;

public interface TuitionPaymentService {
    List<TuitionPaymentDto> findAll();
    TuitionPaymentDto create(TuitionPaymentDto dto);
    void delete(Long id);
}