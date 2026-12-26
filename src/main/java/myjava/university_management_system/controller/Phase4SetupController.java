package myjava.university_management_system.controller;

import myjava.university_management_system.enums.RoomType;
import myjava.university_management_system.enums.TermStatus;
import myjava.university_management_system.service.Phase4SetupService;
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
@RequestMapping("/academics")
public class Phase4SetupController {

    private final Phase4SetupService phase4SetupService;

    public Phase4SetupController(Phase4SetupService phase4SetupService) {
        this.phase4SetupService = phase4SetupService;
    }

    // ---- Academic Years & Semesters ----

    @GetMapping("/calendar")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String calendar(Model model) {
        model.addAttribute("academicYears", phase4SetupService.findAllAcademicYears());
        model.addAttribute("semesters", phase4SetupService.findAllSemesters());
        model.addAttribute("termStatuses", TermStatus.values());
        return "academic/calendar";
    }

    @PostMapping("/years")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createAcademicYear(
            @RequestParam String yearCode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "ACTIVE") TermStatus status,
            RedirectAttributes ra) {
        try {
            phase4SetupService.createAcademicYear(yearCode, startDate, endDate, status);
            ra.addFlashAttribute("successMsg", "Academic year created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create academic year because the code already exists or violates a constraint.");
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/years/{id}/status")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateAcademicYearStatus(@PathVariable Long id,
                                           @RequestParam TermStatus status,
                                           RedirectAttributes ra) {
        try {
            phase4SetupService.updateAcademicYearStatus(id, status);
            ra.addFlashAttribute("successMsg", "Academic year status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/years/{id}/set-current")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String setCurrentAcademicYear(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.setCurrentAcademicYear(id);
            ra.addFlashAttribute("successMsg", "Current academic year updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/years/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteAcademicYear(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.deleteAcademicYear(id);
            ra.addFlashAttribute("successMsg", "Academic year deleted.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this academic year because other records reference it.");
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/semesters")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createSemester(
            @RequestParam Long academicYearId,
            @RequestParam int semesterNo,
            @RequestParam String semesterName,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "ACTIVE") TermStatus status,
            RedirectAttributes ra) {
        try {
            phase4SetupService.createSemester(academicYearId, semesterNo, semesterName, startDate, endDate, status);
            ra.addFlashAttribute("successMsg", "Semester created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create semester because it already exists or violates a constraint.");
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/semesters/{id}/status")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateSemesterStatus(@PathVariable Long id,
                                       @RequestParam TermStatus status,
                                       RedirectAttributes ra) {
        try {
            phase4SetupService.updateSemesterStatus(id, status);
            ra.addFlashAttribute("successMsg", "Semester status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/semesters/{id}/set-current")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String setCurrentSemester(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.setCurrentSemester(id);
            ra.addFlashAttribute("successMsg", "Current semester updated (and its academic year set as current).");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/calendar";
    }

    @PostMapping("/semesters/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteSemester(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.deleteSemester(id);
            ra.addFlashAttribute("successMsg", "Semester deleted.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this semester because other records reference it.");
        }
        return "redirect:/academics/calendar";
    }

    // ---- Rooms ----

    @GetMapping("/rooms")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String rooms(Model model) {
        model.addAttribute("rooms", phase4SetupService.findAllRooms());
        model.addAttribute("roomTypes", RoomType.values());
        return "academic/rooms";
    }

    @PostMapping("/rooms")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createRoom(@RequestParam String roomCode,
                             @RequestParam(required = false) String buildingName,
                             @RequestParam(required = false) String floorNo,
                             @RequestParam(defaultValue = "40") int capacity,
                             @RequestParam(defaultValue = "LECTURE") RoomType roomType,
                             RedirectAttributes ra) {
        try {
            phase4SetupService.createRoom(roomCode, buildingName, floorNo, capacity, roomType);
            ra.addFlashAttribute("successMsg", "Room created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create room because the code already exists or violates a constraint.");
        }
        return "redirect:/academics/rooms";
    }

    @PostMapping("/rooms/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateRoom(@PathVariable Long id,
                             @RequestParam(required = false) String buildingName,
                             @RequestParam(required = false) String floorNo,
                             @RequestParam int capacity,
                             @RequestParam RoomType roomType,
                             RedirectAttributes ra) {
        try {
            phase4SetupService.updateRoom(id, buildingName, floorNo, capacity, roomType);
            ra.addFlashAttribute("successMsg", "Room updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/rooms";
    }

    @PostMapping("/rooms/{id}/toggle")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String toggleRoom(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.toggleRoom(id);
            ra.addFlashAttribute("successMsg", "Room status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/rooms";
    }

    @PostMapping("/rooms/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteRoom(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.deleteRoom(id);
            ra.addFlashAttribute("successMsg", "Room deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this room because class sections or schedules reference it. Disable it instead.");
        }
        return "redirect:/academics/rooms";
    }

    // ---- Assessment Types ----

    @GetMapping("/assessment-types")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String assessmentTypes(Model model) {
        model.addAttribute("assessmentTypes", phase4SetupService.findAllAssessmentTypes());
        model.addAttribute("activeWeightTotal", phase4SetupService.calculateActiveDefaultWeightTotal());
        return "academic/assessment-types";
    }

    @PostMapping("/assessment-types")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createAssessmentType(@RequestParam String typeCode,
                                       @RequestParam String typeName,
                                       @RequestParam BigDecimal defaultWeight,
                                       @RequestParam(defaultValue = "false") boolean attendanceSynced,
                                       @RequestParam(defaultValue = "0") int sortOrder,
                                       RedirectAttributes ra) {
        try {
            phase4SetupService.createAssessmentType(typeCode, typeName, defaultWeight, attendanceSynced, sortOrder);
            ra.addFlashAttribute("successMsg", "Assessment type created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create assessment type because the code already exists or violates a constraint.");
        }
        return "redirect:/academics/assessment-types";
    }

    @PostMapping("/assessment-types/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateAssessmentType(@PathVariable Long id,
                                       @RequestParam String typeName,
                                       @RequestParam BigDecimal defaultWeight,
                                       @RequestParam(defaultValue = "false") boolean attendanceSynced,
                                       @RequestParam(defaultValue = "0") int sortOrder,
                                       RedirectAttributes ra) {
        try {
            phase4SetupService.updateAssessmentType(id, typeName, defaultWeight, attendanceSynced, sortOrder);
            ra.addFlashAttribute("successMsg", "Assessment type updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/assessment-types";
    }

    @PostMapping("/assessment-types/{id}/toggle")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String toggleAssessmentType(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.toggleAssessmentType(id);
            ra.addFlashAttribute("successMsg", "Assessment type status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/assessment-types";
    }

    @PostMapping("/assessment-types/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteAssessmentType(@PathVariable Long id, RedirectAttributes ra) {
        try {
            phase4SetupService.deleteAssessmentType(id);
            ra.addFlashAttribute("successMsg", "Assessment type deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this assessment type because course grading configs reference it. Disable it instead.");
        }
        return "redirect:/academics/assessment-types";
    }
}