package myjava.university_management_system.controller;

import myjava.university_management_system.dto.attendance.StudentAttendanceDto;
import myjava.university_management_system.repository.StudentAttendanceRepository;
import myjava.university_management_system.service.CourseAssignmentService;
import myjava.university_management_system.service.EnrollmentService;
import myjava.university_management_system.service.StudentAttendanceService;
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

import java.time.LocalDate;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    private final StudentAttendanceService attendanceService;
    private final CourseAssignmentService courseAssignmentService;
    private final EnrollmentService enrollmentService;

    public AttendanceController(StudentAttendanceService attendanceService,
                                CourseAssignmentService courseAssignmentService,
                                EnrollmentService enrollmentService) {
        this.attendanceService = attendanceService;
        this.courseAssignmentService = courseAssignmentService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ATTENDANCE_VIEW')")
    public String index(@RequestParam(required = false) Long courseAssignmentId,
                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate sessionDate,
                        Model model) {
        if (courseAssignmentId != null && sessionDate != null) {
            model.addAttribute("attendances", attendanceService.findByCourseAssignmentAndDate(courseAssignmentId, sessionDate));
        } else if (courseAssignmentId != null) {
            model.addAttribute("attendances", attendanceService.findByCourseAssignment(courseAssignmentId));
        } else {
            model.addAttribute("attendances", attendanceService.findAll());
        }
        model.addAttribute("courseAssignments", courseAssignmentService.findAll());
        model.addAttribute("enrollments", enrollmentService.findAll());
        model.addAttribute("selectedCourseAssignmentId", courseAssignmentId);
        model.addAttribute("selectedSessionDate", sessionDate);
        model.addAttribute("today", LocalDate.now());
        return "attendance/index";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ATTENDANCE_CREATE')")
    public String create(@RequestParam Long enrollmentId,
                         @RequestParam Long courseAssignmentId,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate sessionDate,
                         @RequestParam(defaultValue = "REGULAR") String sessionSlot,
                         @RequestParam String status,
                         @RequestParam(required = false) String remark,
                         RedirectAttributes ra) {
        try {
            StudentAttendanceDto dto = new StudentAttendanceDto();
            dto.setEnrollmentId(enrollmentId);
            dto.setCourseAssignmentId(courseAssignmentId);
            dto.setSessionDate(sessionDate);
            dto.setSessionSlot(sessionSlot);
            dto.setStatus(status);
            dto.setRemark(remark);
            dto.setRecordedBy(1L);
            attendanceService.create(dto);
            ra.addFlashAttribute("successMsg", "Attendance recorded.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not record attendance because it violates a constraint.");
        }
        return "redirect:/attendance";
    }

    @PostMapping("/{id}/update")
    @PreAuthorize("hasAuthority('ATTENDANCE_EDIT')")
    public String update(@PathVariable Long id,
                         @RequestParam Long enrollmentId,
                         @RequestParam Long courseAssignmentId,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate sessionDate,
                         @RequestParam(defaultValue = "REGULAR") String sessionSlot,
                         @RequestParam String status,
                         @RequestParam(required = false) String remark,
                         RedirectAttributes ra) {
        try {
            StudentAttendanceDto dto = new StudentAttendanceDto();
            dto.setEnrollmentId(enrollmentId);
            dto.setCourseAssignmentId(courseAssignmentId);
            dto.setSessionDate(sessionDate);
            dto.setSessionSlot(sessionSlot);
            dto.setStatus(status);
            dto.setRemark(remark);
            dto.setRecordedBy(1L);
            attendanceService.update(id, dto);
            ra.addFlashAttribute("successMsg", "Attendance updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/attendance";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAuthority('ATTENDANCE_DELETE')")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            attendanceService.delete(id);
            ra.addFlashAttribute("successMsg", "Attendance deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete attendance because other records reference it.");
        }
        return "redirect:/attendance";
    }
}