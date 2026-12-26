package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.finance.TuitionInvoiceDto;
import myjava.university_management_system.model.finance.TuitionInvoice;
import myjava.university_management_system.repository.TuitionInvoiceRepository;
import myjava.university_management_system.service.TuitionInvoiceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TuitionInvoiceServiceImpl implements TuitionInvoiceService {

    private final TuitionInvoiceRepository repository;

    public TuitionInvoiceServiceImpl(TuitionInvoiceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TuitionInvoiceDto> findAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public TuitionInvoiceDto create(TuitionInvoiceDto dto) {
        TuitionInvoice entity = new TuitionInvoice();
        apply(dto, entity);
        if (entity.getInvoiceNumber() == null || entity.getInvoiceNumber().isBlank()) {
            entity.setInvoiceNumber("INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        if (entity.getCreatedBy() == null) {
            entity.setCreatedBy(1L);
        }
        return toDto(repository.save(entity));
    }

    @Override
    public TuitionInvoiceDto update(Long id, TuitionInvoiceDto dto) {
        TuitionInvoice entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invoice not found: " + id));
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void apply(TuitionInvoiceDto dto, TuitionInvoice e) {
        e.setInvoiceNumber(dto.getInvoiceNumber());
        e.setStudentId(dto.getStudentId());
        e.setSemesterId(dto.getSemesterId());
        e.setFeeStructureId(dto.getFeeStructureId());
        e.setInvoiceType(dto.getInvoiceType());
        e.setDescription(dto.getDescription());
        BigDecimal base = dto.getBaseFeeSnapshot() == null ? BigDecimal.ZERO : dto.getBaseFeeSnapshot();
        BigDecimal extra = dto.getExtraFeeSnapshot() == null ? BigDecimal.ZERO : dto.getExtraFeeSnapshot();
        BigDecimal discount = dto.getDiscountAmount() == null ? BigDecimal.ZERO : dto.getDiscountAmount();
        e.setBaseFeeSnapshot(base);
        e.setExtraFeeSnapshot(extra);
        e.setDiscountAmount(discount);
        e.setDiscountReason(dto.getDiscountReason());
        e.setNetDue(base.add(extra).subtract(discount));
        e.setCurrencyCode(dto.getCurrencyCode() == null || dto.getCurrencyCode().isBlank() ? "USD" : dto.getCurrencyCode());
        e.setDueDate(dto.getDueDate());
        e.setStatus(dto.getStatus() == null || dto.getStatus().isBlank() ? "UNPAID" : dto.getStatus());
        if (e.getVersion() == null) e.setVersion(1);
        if (e.getCreatedBy() == null) e.setCreatedBy(1L);
    }

    private TuitionInvoiceDto toDto(TuitionInvoice e) {
        TuitionInvoiceDto dto = new TuitionInvoiceDto();
        dto.setInvoiceId(e.getInvoiceId());
        dto.setInvoiceNumber(e.getInvoiceNumber());
        dto.setStudentId(e.getStudentId());
        dto.setSemesterId(e.getSemesterId());
        dto.setFeeStructureId(e.getFeeStructureId());
        dto.setInvoiceType(e.getInvoiceType());
        dto.setDescription(e.getDescription());
        dto.setBaseFeeSnapshot(e.getBaseFeeSnapshot());
        dto.setExtraFeeSnapshot(e.getExtraFeeSnapshot());
        dto.setDiscountAmount(e.getDiscountAmount());
        dto.setDiscountReason(e.getDiscountReason());
        dto.setNetDue(e.getNetDue());
        dto.setCurrencyCode(e.getCurrencyCode());
        dto.setDueDate(e.getDueDate());
        dto.setStatus(e.getStatus());
        return dto;
    }
}