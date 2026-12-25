package myjava.university_management_system.controller;

import jakarta.validation.Valid;
import myjava.university_management_system.dto.user.UserDtos.PasswordResetForm;
import myjava.university_management_system.dto.user.UserDtos.UserCreateForm;
import myjava.university_management_system.dto.user.UserDtos.UserEditForm;
import myjava.university_management_system.security.CustomUserDetails;
import myjava.university_management_system.service.UserRbacService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
@RequestMapping("/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserRbacService userRbacService;

    public UserController(UserRbacService userRbacService) {
        this.userRbacService = userRbacService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(required = false) Long roleId,
                       @RequestParam(defaultValue = "0") int page,
                       @AuthenticationPrincipal CustomUserDetails principal,
                       Model model) {
        int safePage = Math.max(page, 0);
        model.addAttribute("usersPage", userRbacService.searchUsers(
                q, roleId, PageRequest.of(safePage, 10, Sort.by("username").ascending())));
        model.addAttribute("roles", userRbacService.findAllRoles());
        model.addAttribute("q", q);
        model.addAttribute("selectedRoleId", roleId);
        model.addAttribute("currentUserId", principal != null ? principal.getUserId() : null);
        return "users/list";
    }

    @GetMapping("/new")
    public String showCreate(Model model) {
        model.addAttribute("createForm", new UserCreateForm());
        model.addAttribute("roles", userRbacService.findAllRoles());
        model.addAttribute("userId", null);
        return "users/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("createForm") UserCreateForm form,
                         BindingResult binding,
                         Model model,
                         RedirectAttributes ra) {
        if (binding.hasErrors()) {
            model.addAttribute("roles", userRbacService.findAllRoles());
            model.addAttribute("userId", null);
            return "users/form";
        }
        try {
            userRbacService.createUser(form);
            ra.addFlashAttribute("successMsg", "User account created successfully.");
            return "redirect:/users";
        } catch (IllegalArgumentException | DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", ex instanceof DataIntegrityViolationException
                    ? "Username already exists." : ex.getMessage());
            model.addAttribute("roles", userRbacService.findAllRoles());
            model.addAttribute("userId", null);
            return "users/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEdit(@PathVariable Long id,
                           @AuthenticationPrincipal CustomUserDetails principal,
                           Model model) {
        prepareEditModel(id, userRbacService.getUserEditForm(id), new PasswordResetForm(), principal, model);
        return "users/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("editForm") UserEditForm form,
                         BindingResult binding,
                         @AuthenticationPrincipal CustomUserDetails principal,
                         Model model,
                         RedirectAttributes ra) {
        if (binding.hasErrors()) {
            prepareEditModel(id, form, new PasswordResetForm(), principal, model);
            return "users/form";
        }
        try {
            userRbacService.updateUser(id, form, principal != null ? principal.getUserId() : null);
            ra.addFlashAttribute("successMsg", "User account updated.");
            return "redirect:/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            prepareEditModel(id, form, new PasswordResetForm(), principal, model);
            return "users/form";
        }
    }

    @PostMapping("/{id}/reset-password")
    public String resetPassword(@PathVariable Long id,
                                @Valid @ModelAttribute("resetForm") PasswordResetForm form,
                                BindingResult binding,
                                @AuthenticationPrincipal CustomUserDetails principal,
                                Model model,
                                RedirectAttributes ra) {
        if (binding.hasErrors()) {
            prepareEditModel(id, userRbacService.getUserEditForm(id), form, principal, model);
            return "users/form";
        }
        try {
            userRbacService.resetPassword(id, form);
            ra.addFlashAttribute("successMsg", "Password reset successfully.");
            return "redirect:/users/" + id + "/edit";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("resetErrorMsg", ex.getMessage());
            prepareEditModel(id, userRbacService.getUserEditForm(id), form, principal, model);
            return "users/form";
        }
    }

    @PostMapping("/{id}/toggle-status")
    public String toggleStatus(@PathVariable Long id,
                               @AuthenticationPrincipal CustomUserDetails principal,
                               RedirectAttributes ra) {
        try {
            boolean nowActive = userRbacService.toggleUserStatus(id, principal != null ? principal.getUserId() : null);
            ra.addFlashAttribute("successMsg", nowActive ? "User account activated." : "User account disabled.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/users";
    }

    private void prepareEditModel(Long id, UserEditForm editForm, PasswordResetForm resetForm,
                                  CustomUserDetails principal, Model model) {
        model.addAttribute("userId", id);
        model.addAttribute("userMeta", userRbacService.findUser(id));
        model.addAttribute("editForm", editForm);
        model.addAttribute("resetForm", resetForm);
        model.addAttribute("roles", userRbacService.findAllRoles());
        model.addAttribute("currentUserId", principal != null ? principal.getUserId() : null);
    }
}
