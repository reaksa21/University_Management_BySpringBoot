package myjava.university_management_system.controller;

import myjava.university_management_system.dto.AcademicDtos.DepartmentRequest;
import myjava.university_management_system.dto.AcademicDtos.ProgramRequest;
import myjava.university_management_system.enums.DegreeLevel;
import myjava.university_management_system.enums.DepartmentType;
import myjava.university_management_system.service.AcademicService;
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

@Controller
@RequestMapping("/academics")
public class AcademicController {

    private final AcademicService academicService;

    public AcademicController(AcademicService academicService) {
        this.academicService = academicService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String index(Model model) {
        model.addAttribute("departments", academicService.findAllDepartments());
        model.addAttribute("activeDepartments", academicService.findActiveDepartments());
        model.addAttribute("programs", academicService.findAllPrograms());
        model.addAttribute("departmentTypes", DepartmentType.values());
        model.addAttribute("degreeLevels", DegreeLevel.values());
        model.addAttribute("defaultDegreeLevel", DegreeLevel.BACHELOR);
        return "academic/index";
    }

    @PostMapping("/departments")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createDepartment(@RequestParam String departmentCode,
                                   @RequestParam String departmentName,
                                   @RequestParam DepartmentType departmentType,
                                   @RequestParam(required = false) String description,
                                   RedirectAttributes ra) {
        try {
            academicService.createDepartment(
                    new DepartmentRequest(departmentCode, departmentName, departmentType, description));
            ra.addFlashAttribute("successMsg", "Department created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create department because the code already exists or violates a constraint.");
        }
        return "redirect:/academics";
    }

    @PostMapping("/departments/{id}/toggle")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String toggleDepartment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            academicService.toggleDepartment(id);
            ra.addFlashAttribute("successMsg", "Department status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics";
    }

    @PostMapping("/departments/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteDepartment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            academicService.deleteDepartment(id);
            ra.addFlashAttribute("successMsg", "Department deleted.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this department because other records reference it. Disable it instead.");
        }
        return "redirect:/academics";
    }

    @PostMapping("/programs")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createProgram(@RequestParam Long departmentId,
                                @RequestParam String programCode,
                                @RequestParam String programName,
                                @RequestParam DegreeLevel degreeLevel,
                                @RequestParam int durationYears,
                                @RequestParam(required = false) String description,
                                RedirectAttributes ra) {
        try {
            academicService.createProgram(new ProgramRequest(
                    departmentId, programCode, programName, degreeLevel, durationYears, description));
            ra.addFlashAttribute("successMsg", "Program created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create program because the code already exists or violates a constraint.");
        }
        return "redirect:/academics";
    }

    @PostMapping("/programs/{id}/toggle")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String toggleProgram(@PathVariable Long id, RedirectAttributes ra) {
        try {
            academicService.toggleProgram(id);
            ra.addFlashAttribute("successMsg", "Program status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics";
    }

    @PostMapping("/programs/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteProgram(@PathVariable Long id, RedirectAttributes ra) {
        try {
            academicService.deleteProgram(id);
            ra.addFlashAttribute("successMsg", "Program deleted.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this program because other records reference it. Disable it instead.");
        }
        return "redirect:/academics";
    }
}
