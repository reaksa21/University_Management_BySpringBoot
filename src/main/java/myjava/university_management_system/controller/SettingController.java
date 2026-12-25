package myjava.university_management_system.controller;

import jakarta.validation.Valid;
import myjava.university_management_system.dto.setting.SettingDtos.UniversitySettingForm;
import myjava.university_management_system.enums.CurrencyCode;
import myjava.university_management_system.service.SettingService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/settings")
@PreAuthorize("hasRole('ADMIN')")
public class SettingController {

    private final SettingService settingService;

    public SettingController(SettingService settingService) {
        this.settingService = settingService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("settingForm", settingService.getSettingsForm());
        model.addAttribute("currencies", CurrencyCode.values());
        model.addAttribute("updatedAt", settingService.getLastUpdatedAt());
        return "settings/index";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("settingForm") UniversitySettingForm form,
                       BindingResult binding,
                       Model model,
                       RedirectAttributes ra) {
        if (binding.hasErrors()) {
            model.addAttribute("currencies", CurrencyCode.values());
            model.addAttribute("updatedAt", settingService.getLastUpdatedAt());
            return "settings/index";
        }
        settingService.saveSettings(form);
        ra.addFlashAttribute("successMsg", "University settings saved.");
        return "redirect:/settings";
    }
}
