package myjava.university_management_system.service;

import myjava.university_management_system.dto.finance.TuitionInvoiceDto;

import java.util.List;

public interface TuitionInvoiceService {
    List<TuitionInvoiceDto> findAll();
    TuitionInvoiceDto create(TuitionInvoiceDto dto);
    TuitionInvoiceDto update(Long id, TuitionInvoiceDto dto);
    void delete(Long id);
}