package myjava.university_management_system.controller;

import jakarta.validation.Valid;
import myjava.university_management_system.dto.user.RoleDtos.RoleForm;
import myjava.university_management_system.dto.user.RoleDtos.RolePermissionsForm;
import myjava.university_management_system.enums.DataScope;
import myjava.university_management_system.service.UserRbacService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/roles")
@PreAuthorize("hasRole('ADMIN')")
public class RoleController {

    private final UserRbacService userRbacService;

    public RoleController(UserRbacService userRbacService) {
        this.userRbacService = userRbacService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("roles", userRbacService.findAllRoles());
        model.addAttribute("roleForm", new RoleForm());
        return "roles/list";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("roleForm") RoleForm form,
                         BindingResult binding,
                         Model model,
                         RedirectAttributes ra) {
        if (binding.hasErrors()) {
            model.addAttribute("roles", userRbacService.findAllRoles());
            return "roles/list";
        }
        try {
            Long id = userRbacService.createRole(form);
            ra.addFlashAttribute("successMsg", "Role created. Configure its permissions below.");
            return "redirect:/roles/" + id + "/permissions";
        } catch (IllegalArgumentException | DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", ex instanceof DataIntegrityViolationException
                    ? "Role code already exists." : ex.getMessage());
            model.addAttribute("roles", userRbacService.findAllRoles());
            return "roles/list";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            userRbacService.deleteRole(id);
            ra.addFlashAttribute("successMsg", "Custom role deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/roles";
    }

    @GetMapping("/{id}/permissions")
    public String showPermissions(@PathVariable Long id, Model model) {
        model.addAttribute("roleInfo", userRbacService.findRole(id));
        model.addAttribute("permissionsForm", userRbacService.getRolePermissionsForm(id));
        model.addAttribute("dataScopes", DataScope.values());
        return "roles/permissions";
    }

    @PostMapping("/{id}/permissions")
    public String savePermissions(@PathVariable Long id,
                                  @Valid @ModelAttribute("permissionsForm") RolePermissionsForm form,
                                  BindingResult binding,
                                  Model model,
                                  RedirectAttributes ra) {
        if (binding.hasErrors()) {
            model.addAttribute("roleInfo", userRbacService.findRole(id));
            model.addAttribute("dataScopes", DataScope.values());
            return "roles/permissions";
        }
        try {
            userRbacService.saveRolePermissions(id, form);
            ra.addFlashAttribute("successMsg", "Permissions saved. Affected users should sign out and back in.");
            return "redirect:/roles/" + id + "/permissions";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("roleInfo", userRbacService.findRole(id));
            model.addAttribute("dataScopes", DataScope.values());
            return "roles/permissions";
        }
    }
}
