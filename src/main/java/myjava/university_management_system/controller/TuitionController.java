package myjava.university_management_system.controller;

import myjava.university_management_system.dto.finance.FeeStructureDto;
import myjava.university_management_system.dto.finance.TuitionInvoiceDto;
import myjava.university_management_system.dto.finance.TuitionPaymentDto;
import myjava.university_management_system.repository.ProgramRepository;
import myjava.university_management_system.repository.SemesterRepository;
import myjava.university_management_system.repository.StudentRepository;
import myjava.university_management_system.service.FeeStructureService;
import myjava.university_management_system.service.TuitionInvoiceService;
import myjava.university_management_system.service.TuitionPaymentService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/tuition")
public class TuitionController {

    private final FeeStructureService feeStructureService;
    private final TuitionInvoiceService invoiceService;
    private final TuitionPaymentService paymentService;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final StudentRepository studentRepository;

    public TuitionController(FeeStructureService feeStructureService,
                             TuitionInvoiceService invoiceService,
                             TuitionPaymentService paymentService,
                             ProgramRepository programRepository,
                             SemesterRepository semesterRepository,
                             StudentRepository studentRepository) {
        this.feeStructureService = feeStructureService;
        this.invoiceService = invoiceService;
        this.paymentService = paymentService;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('TUITION_VIEW')")
    public String index(Model model) {
        model.addAttribute("feeStructures", feeStructureService.findAll());
        model.addAttribute("invoices", invoiceService.findAll());
        model.addAttribute("payments", paymentService.findAll());
        model.addAttribute("programs", programRepository.findAll());
        model.addAttribute("semesters", semesterRepository.findAll());
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("today", LocalDate.now());
        return "tuition/index";
    }

    @PostMapping("/fee-structures")
    @PreAuthorize("hasAuthority('TUITION_CREATE')")
    public String createFeeStructure(@RequestParam String feeCode,
                                     @RequestParam Long programId,
                                     @RequestParam Long semesterId,
                                     @RequestParam Byte yearLevel,
                                     @RequestParam String feeName,
                                     @RequestParam BigDecimal tuitionAmount,
                                     @RequestParam(defaultValue = "0") BigDecimal registrationFee,
                                     @RequestParam(defaultValue = "0") BigDecimal labOtherFee,
                                     @RequestParam(defaultValue = "USD") String currencyCode,
                                     @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate defaultDueDate,
                                     RedirectAttributes ra) {
        try {
            FeeStructureDto dto = new FeeStructureDto();
            dto.setFeeCode(feeCode);
            dto.setProgramId(programId);
            dto.setSemesterId(semesterId);
            dto.setYearLevel(yearLevel);
            dto.setFeeName(feeName);
            dto.setTuitionAmount(tuitionAmount);
            dto.setRegistrationFee(registrationFee);
            dto.setLabOtherFee(labOtherFee);
            dto.setCurrencyCode(currencyCode);
            dto.setDefaultDueDate(defaultDueDate);
            dto.setIsActive(Boolean.TRUE);
            feeStructureService.create(dto);
            ra.addFlashAttribute("successMsg", "Fee structure created.");
        } catch (Exception ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/tuition";
    }

    @PostMapping("/fee-structures/{id}/delete")
    @PreAuthorize("hasAuthority('TUITION_DELETE')")
    public String deleteFeeStructure(@PathVariable Long id, RedirectAttributes ra) {
        try {
            feeStructureService.delete(id);
            ra.addFlashAttribute("successMsg", "Fee structure deleted.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete because invoices reference it.");
        }
        return "redirect:/tuition";
    }

    @PostMapping("/invoices")
    @PreAuthorize("hasAuthority('TUITION_CREATE')")
    public String createInvoice(@RequestParam Long studentId,
                                @RequestParam Long semesterId,
                                @RequestParam(required = false) Long feeStructureId,
                                @RequestParam(defaultValue = "TUITION") String invoiceType,
                                @RequestParam(required = false) String description,
                                @RequestParam(defaultValue = "0") BigDecimal baseFeeSnapshot,
                                @RequestParam(defaultValue = "0") BigDecimal extraFeeSnapshot,
                                @RequestParam(defaultValue = "0") BigDecimal discountAmount,
                                @RequestParam(required = false) String discountReason,
                                @RequestParam(defaultValue = "USD") String currencyCode,
                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
                                RedirectAttributes ra) {
        try {
            TuitionInvoiceDto dto = new TuitionInvoiceDto();
            dto.setStudentId(studentId);
            dto.setSemesterId(semesterId);
            dto.setFeeStructureId(feeStructureId);
            dto.setInvoiceType(invoiceType);
            dto.setDescription(description);
            dto.setBaseFeeSnapshot(baseFeeSnapshot);
            dto.setExtraFeeSnapshot(extraFeeSnapshot);
            dto.setDiscountAmount(discountAmount);
            dto.setDiscountReason(discountReason);
            dto.setCurrencyCode(currencyCode);
            dto.setDueDate(dueDate);
            dto.setStatus("UNPAID");
            invoiceService.create(dto);
            ra.addFlashAttribute("successMsg", "Invoice created.");
        } catch (Exception ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/tuition";
    }

    @PostMapping("/invoices/{id}/delete")
    @PreAuthorize("hasAuthority('TUITION_DELETE')")
    public String deleteInvoice(@PathVariable Long id, RedirectAttributes ra) {
        try {
            invoiceService.delete(id);
            ra.addFlashAttribute("successMsg", "Invoice deleted.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete invoice because payments reference it.");
        }
        return "redirect:/tuition";
    }

    @PostMapping("/payments")
    @PreAuthorize("hasAuthority('TUITION_CREATE')")
    public String createPayment(@RequestParam(required = false) String receiptNumber,
                                @RequestParam Long invoiceId,
                                @RequestParam(defaultValue = "PAYMENT") String entryType,
                                @RequestParam BigDecimal amount,
                                @RequestParam(defaultValue = "USD") String currencyCode,
                                @RequestParam(defaultValue = "1.0") BigDecimal exchangeRateToUsd,
                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate paymentDate,
                                @RequestParam(defaultValue = "CASH") String paymentMethod,
                                @RequestParam(required = false) String transactionRef,
                                @RequestParam(required = false) String notes,
                                RedirectAttributes ra) {
        try {
            TuitionPaymentDto dto = new TuitionPaymentDto();
            dto.setReceiptNumber(receiptNumber);
            dto.setInvoiceId(invoiceId);
            dto.setEntryType(entryType);
            dto.setAmount(amount);
            dto.setCurrencyCode(currencyCode);
            dto.setExchangeRateToUsd(exchangeRateToUsd);
            dto.setPaymentDate(paymentDate);
            dto.setPaymentMethod(paymentMethod);
            dto.setTransactionRef(transactionRef);
            dto.setNotes(notes);
            dto.setReceivedBy(1L);
            paymentService.create(dto);
            ra.addFlashAttribute("successMsg", "Payment recorded.");
        } catch (Exception ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/tuition";
    }

    @PostMapping("/payments/{id}/delete")
    @PreAuthorize("hasAuthority('TUITION_DELETE')")
    public String deletePayment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            paymentService.delete(id);
            ra.addFlashAttribute("successMsg", "Payment deleted.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete payment.");
        }
        return "redirect:/tuition";
    }
}