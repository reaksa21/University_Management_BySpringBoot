package myjava.university_management_system.controller;

import jakarta.validation.Valid;
import myjava.university_management_system.dto.parent.ParentFormDto;
import myjava.university_management_system.dto.parent.ParentListDto;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.service.ParentService;
import org.springframework.data.domain.Page;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/parents")
public class ParentController {

    private final ParentService parentService;

    public ParentController(ParentService parentService) {
        this.parentService = parentService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PARENT_VIEW') or hasRole('ADMIN')")
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        Page<ParentListDto> parentsPage = parentService.search(q, page, 10);
        model.addAttribute("parentsPage", parentsPage);
        model.addAttribute("q", q);
        return "parents/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAuthority('PARENT_CREATE') or hasRole('ADMIN')")
    public String createForm(Model model) {
        ParentFormDto form = new ParentFormDto();
        form.setParentCode(parentService.previewNextCode());
        model.addAttribute("parentForm", form);
        model.addAttribute("genders", Gender.values());
        model.addAttribute("isEdit", false);
        return "parents/form";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PARENT_CREATE') or hasRole('ADMIN')")
    public String create(@Valid @ModelAttribute("parentForm") ParentFormDto form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            form.setParentCode(parentService.previewNextCode());
            model.addAttribute("genders", Gender.values());
            model.addAttribute("isEdit", false);
            return "parents/form";
        }
        try {
            parentService.create(form);
            redirectAttributes.addFlashAttribute("successMsg", "Parent created successfully.");
            return "redirect:/parents";
        } catch (IllegalArgumentException ex) {
            form.setParentCode(parentService.previewNextCode());
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("genders", Gender.values());
            model.addAttribute("isEdit", false);
            return "parents/form";
        }
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAuthority('PARENT_EDIT') or hasRole('ADMIN')")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("parentForm", parentService.getFormById(id));
            model.addAttribute("genders", Gender.values());
            model.addAttribute("isEdit", true);
            return "parents/form";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());
            return "redirect:/parents";
        }
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAuthority('PARENT_EDIT') or hasRole('ADMIN')")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("parentForm") ParentFormDto form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            form.setParentId(id);
            model.addAttribute("genders", Gender.values());
            model.addAttribute("isEdit", true);
            return "parents/form";
        }
        try {
            parentService.update(id, form);
            redirectAttributes.addFlashAttribute("successMsg", "Parent updated successfully.");
            return "redirect:/parents";
        } catch (IllegalArgumentException ex) {
            form.setParentId(id);
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("genders", Gender.values());
            model.addAttribute("isEdit", true);
            return "parents/form";
        }
    }

    @PostMapping("/{id}/toggle-status")
    @PreAuthorize("hasAuthority('PARENT_EDIT') or hasAuthority('PARENT_DELETE') or hasRole('ADMIN')")
    public String toggleStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            parentService.toggleStatus(id);
            redirectAttributes.addFlashAttribute("successMsg", "Parent status updated.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/parents";
    }
}
