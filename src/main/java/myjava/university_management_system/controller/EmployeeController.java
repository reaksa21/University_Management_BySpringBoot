package myjava.university_management_system.controller;

import myjava.university_management_system.dto.people.LeaveRequestDto;
import myjava.university_management_system.enums.EmployeeType;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.model.academic.Department;
import myjava.university_management_system.model.people.Employee;
import myjava.university_management_system.repository.DepartmentRepository;
import myjava.university_management_system.repository.EmployeeRepository;
import myjava.university_management_system.service.LeaveRequestService;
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
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final LeaveRequestService leaveRequestService;

    public EmployeeController(EmployeeRepository employeeRepository,
                              DepartmentRepository departmentRepository,
                              LeaveRequestService leaveRequestService) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.leaveRequestService = leaveRequestService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('EMPLOYEE_VIEW')")
    public String index(Model model) {
        model.addAttribute("employees", employeeRepository.findAllWithDepartment());
        model.addAttribute("departments", departmentRepository.findAll());
        model.addAttribute("leaveRequests", leaveRequestService.findAll());
        model.addAttribute("employeeTypes", EmployeeType.values());
        model.addAttribute("genders", Gender.values());
        model.addAttribute("today", LocalDate.now());
        return "employees/index";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('EMPLOYEE_CREATE')")
    public String createEmployee(@RequestParam String employeeCode,
                                 @RequestParam Long departmentId,
                                 @RequestParam String fullName,
                                 @RequestParam(required = false) Gender gender,
                                 @RequestParam String jobTitle,
                                 @RequestParam EmployeeType employeeType,
                                 @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hireDate,
                                 @RequestParam BigDecimal baseSalary,
                                 @RequestParam(required = false) String phone,
                                 @RequestParam(required = false) String email,
                                 RedirectAttributes ra) {
        try {
            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new IllegalArgumentException("Department not found: " + departmentId));
            Employee employee = new Employee(employeeCode, department, fullName, gender, jobTitle, employeeType, hireDate, baseSalary);
            employee.setPhone(phone);
            employee.setEmail(email);
            employeeRepository.save(employee);
            ra.addFlashAttribute("successMsg", "Employee created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create employee because the code already exists or violates a constraint.");
        }
        return "redirect:/employees";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAuthority('EMPLOYEE_DELETE')")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes ra) {
        try {
            employeeRepository.deleteById(id);
            ra.addFlashAttribute("successMsg", "Employee deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this employee because other records reference them.");
        }
        return "redirect:/employees";
    }

    @PostMapping("/leave")
    @PreAuthorize("hasAuthority('EMPLOYEE_CREATE')")
    public String createLeave(@RequestParam Long employeeId,
                              @RequestParam String leaveType,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                              @RequestParam(defaultValue = "true") boolean isPaidLeave,
                              @RequestParam(required = false) String reason,
                              RedirectAttributes ra) {
        try {
            LeaveRequestDto dto = new LeaveRequestDto();
            dto.setEmployeeId(employeeId);
            dto.setLeaveType(leaveType);
            dto.setStartDate(startDate);
            dto.setEndDate(endDate);
            dto.setIsPaidLeave(isPaidLeave);
            dto.setReason(reason);
            leaveRequestService.create(dto);
            ra.addFlashAttribute("successMsg", "Leave request submitted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not submit leave request because of a constraint.");
        }
        return "redirect:/employees";
    }

    @PostMapping("/leave/{id}/review")
    @PreAuthorize("hasAuthority('EMPLOYEE_EDIT')")
    public String reviewLeave(@PathVariable Long id,
                              @RequestParam String status,
                              @RequestParam(required = false) String reviewNote,
                              RedirectAttributes ra) {
        try {
            leaveRequestService.review(id, status, reviewNote);
            ra.addFlashAttribute("successMsg", "Leave request updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/employees";
    }

    @PostMapping("/leave/{id}/delete")
    @PreAuthorize("hasAuthority('EMPLOYEE_DELETE')")
    public String deleteLeave(@PathVariable Long id, RedirectAttributes ra) {
        try {
            leaveRequestService.delete(id);
            ra.addFlashAttribute("successMsg", "Leave request deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/employees";
    }
}