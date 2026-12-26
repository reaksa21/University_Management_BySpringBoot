package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.finance.TuitionPaymentDto;
import myjava.university_management_system.model.finance.TuitionPayment;
import myjava.university_management_system.repository.TuitionPaymentRepository;
import myjava.university_management_system.service.TuitionPaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TuitionPaymentServiceImpl implements TuitionPaymentService {

    private final TuitionPaymentRepository repository;

    public TuitionPaymentServiceImpl(TuitionPaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TuitionPaymentDto> findAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public TuitionPaymentDto create(TuitionPaymentDto dto) {
        TuitionPayment entity = new TuitionPayment();
        entity.setReceiptNumber(dto.getReceiptNumber() == null || dto.getReceiptNumber().isBlank()
                ? "RCP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
                : dto.getReceiptNumber());
        entity.setInvoiceId(dto.getInvoiceId());
        entity.setEntryType(dto.getEntryType() == null || dto.getEntryType().isBlank() ? "PAYMENT" : dto.getEntryType());
        entity.setAmount(dto.getAmount() == null ? BigDecimal.ZERO : dto.getAmount());
        entity.setCurrencyCode(dto.getCurrencyCode() == null || dto.getCurrencyCode().isBlank() ? "USD" : dto.getCurrencyCode());
        entity.setExchangeRateToUsd(dto.getExchangeRateToUsd() == null ? BigDecimal.ONE : dto.getExchangeRateToUsd());
        entity.setPaymentDate(dto.getPaymentDate());
        entity.setPaymentMethod(dto.getPaymentMethod());
        entity.setTransactionRef(dto.getTransactionRef());
        entity.setNotes(dto.getNotes());
        entity.setReceivedBy(dto.getReceivedBy() == null ? 1L : dto.getReceivedBy());
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private TuitionPaymentDto toDto(TuitionPayment e) {
        TuitionPaymentDto dto = new TuitionPaymentDto();
        dto.setPaymentId(e.getPaymentId());
        dto.setReceiptNumber(e.getReceiptNumber());
        dto.setInvoiceId(e.getInvoiceId());
        dto.setEntryType(e.getEntryType());
        dto.setAmount(e.getAmount());
        dto.setCurrencyCode(e.getCurrencyCode());
        dto.setExchangeRateToUsd(e.getExchangeRateToUsd());
        dto.setPaymentDate(e.getPaymentDate());
        dto.setPaymentMethod(e.getPaymentMethod());
        dto.setTransactionRef(e.getTransactionRef());
        dto.setNotes(e.getNotes());
        dto.setReceivedBy(e.getReceivedBy());
        return dto;
    }
}