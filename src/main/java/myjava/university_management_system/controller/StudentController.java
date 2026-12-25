package myjava.university_management_system.controller;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import myjava.university_management_system.dto.AcademicDtos.ProgramRow;
import myjava.university_management_system.dto.StudentDtos.StudentForm;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.enums.StudentStatus;
import myjava.university_management_system.service.AcademicService;
import myjava.university_management_system.service.StudentService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final AcademicService academicService;

    public StudentController(StudentService studentService, AcademicService academicService) {
        this.studentService = studentService;
        this.academicService = academicService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('STUDENT_VIEW')")
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        var pageable = PageRequest.of(Math.max(page, 0), 15, Sort.by("studentCode").ascending());
        model.addAttribute("studentsPage", studentService.search(q, pageable));
        model.addAttribute("q", q);
        return "students/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAuthority('STUDENT_CREATE')")
    public String newForm(Model model) {
        StudentForm form = new StudentForm();
        form.setStudentCode(studentService.previewNextCode());
        if (form.getCurrentYearLevel() == null) {
            form.setCurrentYearLevel(1);
        }
        if (form.getEnrollmentDate() == null) {
            form.setEnrollmentDate(LocalDate.now());
        }
        if (form.getStatus() == null) {
            form.setStatus(StudentStatus.ACTIVE);
        }
        prepareFormModel(model, form, null);
        return "students/form";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('STUDENT_CREATE')")
    public String create(@Valid @ModelAttribute("studentForm") StudentForm form,
                         BindingResult binding,
                         @RequestParam(value = "photo", required = false) MultipartFile photo,
                         Model model,
                         RedirectAttributes ra) {
        if (binding.hasErrors()) {
            form.setStudentCode(studentService.previewNextCode());
            prepareFormModel(model, form, null);
            return "students/form";
        }
        try {
            studentService.create(form, photo);
            ra.addFlashAttribute("successMsg", "Student registered successfully.");
            return "redirect:/students";
        } catch (IllegalArgumentException ex) {
            form.setStudentCode(studentService.previewNextCode());
            model.addAttribute("errorMsg", ex.getMessage());
            prepareFormModel(model, form, null);
            return "students/form";
        } catch (DataIntegrityViolationException ex) {
            form.setStudentCode(studentService.previewNextCode());
            model.addAttribute("errorMsg", "Could not save student due to a duplicate code or database constraint.");
            prepareFormModel(model, form, null);
            return "students/form";
        }
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAuthority('STUDENT_EDIT')")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        try {
            prepareFormModel(model, studentService.loadForm(id), id);
            return "students/form";
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
            return "redirect:/students";
        }
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAuthority('STUDENT_EDIT')")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("studentForm") StudentForm form,
                         BindingResult binding,
                         @RequestParam(value = "photo", required = false) MultipartFile photo,
                         Model model,
                         RedirectAttributes ra) {
        if (binding.hasErrors()) {
            prepareFormModel(model, form, id);
            return "students/form";
        }
        try {
            studentService.update(id, form, photo);
            ra.addFlashAttribute("successMsg", "Student updated successfully.");
            return "redirect:/students";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            prepareFormModel(model, form, id);
            return "students/form";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", "Could not update student due to a database constraint.");
            prepareFormModel(model, form, id);
            return "students/form";
        }
    }

    @PostMapping("/{id}/promote")
    @PreAuthorize("hasAuthority('STUDENT_EDIT')")
    public String promote(@PathVariable Long id, RedirectAttributes ra) {
        try {
            studentService.promote(id);
            ra.addFlashAttribute("successMsg", "Student promoted to the next year level.");
        } catch (IllegalStateException | IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/students";
    }

    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasAuthority('STUDENT_DELETE')")
    public String deactivate(@PathVariable Long id, RedirectAttributes ra) {
        try {
            studentService.deactivate(id);
            ra.addFlashAttribute("successMsg", "Student marked as suspended.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/students";
    }

    private void prepareFormModel(Model model, StudentForm form, Long studentId) {
        List<ProgramRow> programs = new ArrayList<>(academicService.findActivePrograms());
        if (studentId != null && form.getProgramId() != null) {
            Long currentProgramId = form.getProgramId();
            boolean present = programs.stream().anyMatch(p -> currentProgramId.equals(p.programId()));
            if (!present) {
                academicService.findAllPrograms().stream()
                        .filter(p -> currentProgramId.equals(p.programId()))
                        .findFirst()
                        .ifPresent(programs::add);
            }
        }

        model.addAttribute("studentForm", form);
        model.addAttribute("studentId", studentId);
        model.addAttribute("programs", programs);
        model.addAttribute("genders", Gender.values());
        model.addAttribute("statuses", StudentStatus.values());
    }
}
