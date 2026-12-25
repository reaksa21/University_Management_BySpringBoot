package myjava.university_management_system.controller;

import jakarta.validation.Valid;
import myjava.university_management_system.dto.teacher.TeacherFormDto;
import myjava.university_management_system.dto.teacher.TeacherListDto;
import myjava.university_management_system.enums.ContractType;
import myjava.university_management_system.enums.CurrencyCode;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.repository.DepartmentRepository;
import myjava.university_management_system.repository.EmployeeRepository;
import myjava.university_management_system.service.TeacherService;
import org.springframework.data.domain.Page;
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
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public TeacherController(TeacherService teacherService,
                             DepartmentRepository departmentRepository,
                             EmployeeRepository employeeRepository) {
        this.teacherService = teacherService;
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('TEACHER_VIEW') or hasRole('ADMIN')")
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        Page<TeacherListDto> teachersPage = teacherService.search(q, page, 10);
        model.addAttribute("teachersPage", teachersPage);
        model.addAttribute("q", q);
        return "teachers/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAuthority('TEACHER_CREATE') or hasRole('ADMIN')")
    public String createForm(Model model) {
        TeacherFormDto form = new TeacherFormDto();
        form.setTeacherCode(teacherService.previewNextTeacherCode());
        form.setEmployeeCode(teacherService.previewNextEmployeeCode());
        model.addAttribute("teacherForm", form);
        model.addAttribute("isEdit", false);
        populateDropdowns(model);
        return "teachers/form";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('TEACHER_CREATE') or hasRole('ADMIN')")
    public String create(@Valid @ModelAttribute("teacherForm") TeacherFormDto form,
                         BindingResult bindingResult,
                         @RequestParam(value = "photo", required = false) MultipartFile photo,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            form.setTeacherCode(teacherService.previewNextTeacherCode());
            form.setEmployeeCode(teacherService.previewNextEmployeeCode());
            model.addAttribute("isEdit", false);
            populateDropdowns(model);
            return "teachers/form";
        }
        try {
            teacherService.create(form, photo);
            redirectAttributes.addFlashAttribute("successMsg", "Teacher created successfully.");
            return "redirect:/teachers";
        } catch (IllegalArgumentException ex) {
            form.setTeacherCode(teacherService.previewNextTeacherCode());
            form.setEmployeeCode(teacherService.previewNextEmployeeCode());
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("isEdit", false);
            populateDropdowns(model);
            return "teachers/form";
        }
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAuthority('TEACHER_EDIT') or hasRole('ADMIN')")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("teacherForm", teacherService.getFormById(id));
            model.addAttribute("isEdit", true);
            populateDropdowns(model);
            return "teachers/form";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());
            return "redirect:/teachers";
        }
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAuthority('TEACHER_EDIT') or hasRole('ADMIN')")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("teacherForm") TeacherFormDto form,
                         BindingResult bindingResult,
                         @RequestParam(value = "photo", required = false) MultipartFile photo,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            form.setTeacherId(id);
            model.addAttribute("isEdit", true);
            populateDropdowns(model);
            return "teachers/form";
        }
        try {
            teacherService.update(id, form, photo);
            redirectAttributes.addFlashAttribute("successMsg", "Teacher updated successfully.");
            return "redirect:/teachers";
        } catch (IllegalArgumentException ex) {
            form.setTeacherId(id);
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("isEdit", true);
            populateDropdowns(model);
            return "teachers/form";
        }
    }

    @PostMapping("/{id}/toggle-status")
    @PreAuthorize("hasAuthority('TEACHER_EDIT') or hasAuthority('TEACHER_DELETE') or hasRole('ADMIN')")
    public String toggleStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            teacherService.toggleStatus(id);
            redirectAttributes.addFlashAttribute("successMsg", "Teacher status updated.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/teachers";
    }

    private void populateDropdowns(Model model) {
        model.addAttribute("departments", departmentRepository.findAll(Sort.by("departmentName").ascending()));
        model.addAttribute("unlinkedEmployees", employeeRepository.findUnlinkedEmployees());
        model.addAttribute("genders", Gender.values());
        model.addAttribute("contractTypes", ContractType.values());
        model.addAttribute("currencies", CurrencyCode.values());
        model.addAttribute("statuses", EmployeeStatus.values());
    }
}
