package myjava.university_management_system.controller;

import myjava.university_management_system.dto.payroll.PayrollItemDto;
import myjava.university_management_system.dto.payroll.PayrollRunDto;
import myjava.university_management_system.model.people.Employee;
import myjava.university_management_system.repository.EmployeeRepository;
import myjava.university_management_system.service.PayrollItemService;
import myjava.university_management_system.service.PayrollRunService;
import org.springframework.dao.DataIntegrityViolationException;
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

@Controller
@RequestMapping("/payroll")
public class PayrollController {

    private final PayrollRunService payrollRunService;
    private final PayrollItemService payrollItemService;
    private final EmployeeRepository employeeRepository;

    public PayrollController(PayrollRunService payrollRunService,
                             PayrollItemService payrollItemService,
                             EmployeeRepository employeeRepository) {
        this.payrollRunService = payrollRunService;
        this.payrollItemService = payrollItemService;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PAYROLL_VIEW')")
    public String index(Model model) {
        model.addAttribute("payrollRuns", payrollRunService.findAll());
        model.addAttribute("payrollItems", payrollItemService.findAll());
        model.addAttribute("employees", employeeRepository.findAll());
        return "payroll/index";
    }

    @PostMapping("/runs")
    @PreAuthorize("hasAuthority('PAYROLL_CREATE')")
    public String createRun(@RequestParam Short payYear,
                            @RequestParam Byte payMonth,
                            @RequestParam(required = false) String periodCode,
                            @RequestParam(defaultValue = "26") BigDecimal standardWorkingDays,
                            @RequestParam(defaultValue = "8") BigDecimal hoursPerDay,
                            @RequestParam(defaultValue = "1.5") BigDecimal otRateMultiplier,
                            @RequestParam(defaultValue = "USD") String currencyCode,
                            @RequestParam(required = false) String notes,
                            RedirectAttributes ra) {
        try {
            PayrollRunDto dto = new PayrollRunDto();
            dto.setPayYear(payYear);
            dto.setPayMonth(payMonth);
            dto.setPeriodCode(periodCode);
            dto.setStandardWorkingDays(standardWorkingDays);
            dto.setHoursPerDay(hoursPerDay);
            dto.setOtRateMultiplier(otRateMultiplier);
            dto.setCurrencyCode(currencyCode);
            dto.setNotes(notes);
            payrollRunService.create(dto);
            ra.addFlashAttribute("successMsg", "Payroll run created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create payroll run because of a constraint.");
        }
        return "redirect:/payroll";
    }

    @PostMapping("/runs/{id}/status")
    @PreAuthorize("hasAuthority('PAYROLL_APPROVE')")
    public String updateRunStatus(@PathVariable Long id, @RequestParam String status, RedirectAttributes ra) {
        try {
            payrollRunService.updateStatus(id, status);
            ra.addFlashAttribute("successMsg", "Payroll run status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/payroll";
    }

    @PostMapping("/runs/{id}/delete")
    @PreAuthorize("hasAuthority('PAYROLL_DELETE')")
    public String deleteRun(@PathVariable Long id, RedirectAttributes ra) {
        try {
            payrollRunService.delete(id);
            ra.addFlashAttribute("successMsg", "Payroll run deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete payroll run because items reference it.");
        }
        return "redirect:/payroll";
    }

    @PostMapping("/items")
    @PreAuthorize("hasAuthority('PAYROLL_CREATE')")
    public String createItem(@RequestParam Long payrollRunId,
                             @RequestParam Long employeeId,
                             @RequestParam(required = false) BigDecimal presentDays,
                             @RequestParam(required = false) BigDecimal paidLeaveDays,
                             @RequestParam(required = false) BigDecimal unpaidAbsentDays,
                             @RequestParam(required = false) BigDecimal otHours,
                             @RequestParam(required = false) BigDecimal otPay,
                             @RequestParam(required = false) BigDecimal allowanceBonus,
                             @RequestParam(required = false) BigDecimal absenceDeduction,
                             @RequestParam(required = false) BigDecimal taxOtherDeduction,
                             @RequestParam(required = false) String adjustmentNote,
                             RedirectAttributes ra) {
        try {
            Employee employee = employeeRepository.findByIdWithDepartment(employeeId)
                    .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + employeeId));
            PayrollItemDto dto = new PayrollItemDto();
            dto.setPayrollRunId(payrollRunId);
            dto.setEmployeeId(employeeId);
            dto.setDepartmentNameSnapshot(employee.getDepartment() != null ? employee.getDepartment().getDepartmentName() : null);
            dto.setJobTitleSnapshot(employee.getJobTitle());
            dto.setBankNameSnapshot(employee.getBankName());
            dto.setBankAccountSnapshot(employee.getBankAccountNumber());
            dto.setBaseSalarySnapshot(employee.getBaseSalary());
            dto.setPresentDays(presentDays);
            dto.setPaidLeaveDays(paidLeaveDays);
            dto.setUnpaidAbsentDays(unpaidAbsentDays);
            dto.setOtHours(otHours);
            dto.setOtPay(otPay);
            dto.setAllowanceBonus(allowanceBonus);
            dto.setAbsenceDeduction(absenceDeduction);
            dto.setTaxOtherDeduction(taxOtherDeduction);
            dto.setCurrencyCode(employee.getSalaryCurrency() != null ? employee.getSalaryCurrency().name() : "USD");
            dto.setAdjustmentNote(adjustmentNote);
            payrollItemService.create(dto);
            ra.addFlashAttribute("successMsg", "Payroll item created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create payroll item because of a constraint.");
        }
        return "redirect:/payroll";
    }

    @PostMapping("/items/{id}/delete")
    @PreAuthorize("hasAuthority('PAYROLL_DELETE')")
    public String deleteItem(@PathVariable Long id, RedirectAttributes ra) {
        try {
            payrollItemService.delete(id);
            ra.addFlashAttribute("successMsg", "Payroll item deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/payroll";
    }
}