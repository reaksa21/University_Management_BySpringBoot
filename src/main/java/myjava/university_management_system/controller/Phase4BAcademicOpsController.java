package myjava.university_management_system.controller;

import myjava.university_management_system.dto.academic.ClassScheduleDto;
import myjava.university_management_system.dto.academic.ClassSectionDto;
import myjava.university_management_system.dto.academic.CourseAssignmentDto;
import myjava.university_management_system.dto.academic.CourseDto;
import myjava.university_management_system.dto.academic.EnrollmentDto;
import myjava.university_management_system.repository.AcademicYearRepository;
import myjava.university_management_system.repository.ProgramRepository;
import myjava.university_management_system.repository.RoomRepository;
import myjava.university_management_system.repository.SemesterRepository;
import myjava.university_management_system.repository.ShiftRepository;
import myjava.university_management_system.repository.StudentRepository;
import myjava.university_management_system.repository.TeacherRepository;
import myjava.university_management_system.service.ClassScheduleService;
import myjava.university_management_system.service.ClassSectionService;
import myjava.university_management_system.service.CourseAssignmentService;
import myjava.university_management_system.service.CourseService;
import myjava.university_management_system.service.EnrollmentService;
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
import java.time.LocalTime;

@Controller
@RequestMapping("/academics")
public class Phase4BAcademicOpsController {

    private final CourseService courseService;
    private final ClassSectionService classSectionService;
    private final CourseAssignmentService courseAssignmentService;
    private final EnrollmentService enrollmentService;
    private final ClassScheduleService classScheduleService;
    private final ProgramRepository programRepository;
    private final AcademicYearRepository academicYearRepository;
    private final SemesterRepository semesterRepository;
    private final RoomRepository roomRepository;
    private final ShiftRepository shiftRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    public Phase4BAcademicOpsController(
            CourseService courseService,
            ClassSectionService classSectionService,
            CourseAssignmentService courseAssignmentService,
            EnrollmentService enrollmentService,
            ClassScheduleService classScheduleService,
            ProgramRepository programRepository,
            AcademicYearRepository academicYearRepository,
            SemesterRepository semesterRepository,
            RoomRepository roomRepository,
            ShiftRepository shiftRepository,
            TeacherRepository teacherRepository,
            StudentRepository studentRepository) {
        this.courseService = courseService;
        this.classSectionService = classSectionService;
        this.courseAssignmentService = courseAssignmentService;
        this.enrollmentService = enrollmentService;
        this.classScheduleService = classScheduleService;
        this.programRepository = programRepository;
        this.academicYearRepository = academicYearRepository;
        this.semesterRepository = semesterRepository;
        this.roomRepository = roomRepository;
        this.shiftRepository = shiftRepository;
        this.teacherRepository = teacherRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping("/courses")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String courses(@RequestParam(required = false) Long programId, Model model) {
        model.addAttribute("courses", programId != null ? courseService.findByProgram(programId) : courseService.findAll());
        model.addAttribute("programs", programRepository.findAll());
        model.addAttribute("selectedProgramId", programId);
        return "academic/courses";
    }

    @PostMapping("/courses")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createCourse(
            @RequestParam Long programId,
            @RequestParam String courseCode,
            @RequestParam String courseName,
            @RequestParam Byte yearLevel,
            @RequestParam Byte defaultSemesterNo,
            @RequestParam BigDecimal credits,
            @RequestParam(required = false) String description,
            @RequestParam(defaultValue = "true") boolean isActive,
            RedirectAttributes ra) {
        try {
            CourseDto dto = new CourseDto();
            dto.setProgramId(programId);
            dto.setCourseCode(courseCode);
            dto.setCourseName(courseName);
            dto.setYearLevel(yearLevel);
            dto.setDefaultSemesterNo(defaultSemesterNo);
            dto.setCredits(credits);
            dto.setDescription(description);
            dto.setIsActive(isActive);
            courseService.create(dto);
            ra.addFlashAttribute("successMsg", "Course created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create course because the code already exists or violates a constraint.");
        }
        return "redirect:/academics/courses";
    }

    @PostMapping("/courses/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateCourse(
            @PathVariable Long id,
            @RequestParam Long programId,
            @RequestParam String courseCode,
            @RequestParam String courseName,
            @RequestParam Byte yearLevel,
            @RequestParam Byte defaultSemesterNo,
            @RequestParam BigDecimal credits,
            @RequestParam(required = false) String description,
            @RequestParam(defaultValue = "true") boolean isActive,
            RedirectAttributes ra) {
        try {
            CourseDto dto = new CourseDto();
            dto.setProgramId(programId);
            dto.setCourseCode(courseCode);
            dto.setCourseName(courseName);
            dto.setYearLevel(yearLevel);
            dto.setDefaultSemesterNo(defaultSemesterNo);
            dto.setCredits(credits);
            dto.setDescription(description);
            dto.setIsActive(isActive);
            courseService.update(id, dto);
            ra.addFlashAttribute("successMsg", "Course updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/courses";
    }

    @PostMapping("/courses/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes ra) {
        try {
            courseService.delete(id);
            ra.addFlashAttribute("successMsg", "Course deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this course because class assignments reference it.");
        }
        return "redirect:/academics/courses";
    }

    @GetMapping("/class-sections")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String classSections(@RequestParam(required = false) Long semesterId, Model model) {
        model.addAttribute("classSections", semesterId != null ? classSectionService.findBySemester(semesterId) : classSectionService.findAll());
        model.addAttribute("programs", programRepository.findAll());
        model.addAttribute("academicYears", academicYearRepository.findAll());
        model.addAttribute("semesters", semesterRepository.findAll());
        model.addAttribute("rooms", roomRepository.findAll());
        model.addAttribute("shifts", shiftRepository.findAll());
        model.addAttribute("teachers", teacherRepository.findAll());
        model.addAttribute("selectedSemesterId", semesterId);
        return "academic/class-sections";
    }

    @PostMapping("/class-sections")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createClassSection(
            @RequestParam String sectionCode,
            @RequestParam String sectionName,
            @RequestParam Long programId,
            @RequestParam Long academicYearId,
            @RequestParam Long semesterId,
            @RequestParam Byte yearLevel,
            @RequestParam(required = false) String roomId,
            @RequestParam Long shiftId,
            @RequestParam(required = false) String advisorTeacherId,
            @RequestParam Integer maxCapacity,
            @RequestParam(defaultValue = "ACTIVE") String status,
            RedirectAttributes ra) {
        try {
            ClassSectionDto dto = new ClassSectionDto();
            dto.setSectionCode(sectionCode);
            dto.setSectionName(sectionName);
            dto.setProgramId(programId);
            dto.setAcademicYearId(academicYearId);
            dto.setSemesterId(semesterId);
            dto.setYearLevel(yearLevel);
            dto.setRoomId(toLong(roomId));
            dto.setShiftId(shiftId);
            dto.setAdvisorTeacherId(toLong(advisorTeacherId));
            dto.setMaxCapacity(maxCapacity);
            dto.setStatus(status);
            classSectionService.create(dto);
            ra.addFlashAttribute("successMsg", "Class section created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create class section because the code already exists or violates a constraint.");
        }
        return "redirect:/academics/class-sections";
    }

    @PostMapping("/class-sections/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateClassSection(
            @PathVariable Long id,
            @RequestParam String sectionCode,
            @RequestParam String sectionName,
            @RequestParam Long programId,
            @RequestParam Long academicYearId,
            @RequestParam Long semesterId,
            @RequestParam Byte yearLevel,
            @RequestParam(required = false) String roomId,
            @RequestParam Long shiftId,
            @RequestParam(required = false) String advisorTeacherId,
            @RequestParam Integer maxCapacity,
            @RequestParam(defaultValue = "ACTIVE") String status,
            RedirectAttributes ra) {
        try {
            ClassSectionDto dto = new ClassSectionDto();
            dto.setSectionCode(sectionCode);
            dto.setSectionName(sectionName);
            dto.setProgramId(programId);
            dto.setAcademicYearId(academicYearId);
            dto.setSemesterId(semesterId);
            dto.setYearLevel(yearLevel);
            dto.setRoomId(toLong(roomId));
            dto.setShiftId(shiftId);
            dto.setAdvisorTeacherId(toLong(advisorTeacherId));
            dto.setMaxCapacity(maxCapacity);
            dto.setStatus(status);
            classSectionService.update(id, dto);
            ra.addFlashAttribute("successMsg", "Class section updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/class-sections";
    }

    @PostMapping("/class-sections/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteClassSection(@PathVariable Long id, RedirectAttributes ra) {
        try {
            classSectionService.delete(id);
            ra.addFlashAttribute("successMsg", "Class section deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this class section because assignments or enrollments reference it.");
        }
        return "redirect:/academics/class-sections";
    }

    @GetMapping("/course-assignments")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String courseAssignments(@RequestParam(required = false) Long semesterId, Model model) {
        model.addAttribute("courseAssignments", semesterId != null ? courseAssignmentService.findBySemester(semesterId) : courseAssignmentService.findAll());
        model.addAttribute("courses", courseService.findAll());
        model.addAttribute("classSections", classSectionService.findAll());
        model.addAttribute("semesters", semesterRepository.findAll());
        model.addAttribute("teachers", teacherRepository.findAll());
        model.addAttribute("selectedSemesterId", semesterId);
        return "academic/course-assignments";
    }

    @PostMapping("/course-assignments")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createCourseAssignment(
            @RequestParam Long courseId,
            @RequestParam Long classSectionId,
            @RequestParam Long semesterId,
            @RequestParam Long teacherId,
            @RequestParam(defaultValue = "ACTIVE") String status,
            RedirectAttributes ra) {
        try {
            CourseAssignmentDto dto = new CourseAssignmentDto();
            dto.setCourseId(courseId);
            dto.setClassSectionId(classSectionId);
            dto.setSemesterId(semesterId);
            dto.setTeacherId(teacherId);
            dto.setStatus(status);
            courseAssignmentService.create(dto);
            ra.addFlashAttribute("successMsg", "Course assignment created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create course assignment because it violates a constraint.");
        }
        return "redirect:/academics/course-assignments";
    }

    @PostMapping("/course-assignments/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateCourseAssignment(
            @PathVariable Long id,
            @RequestParam Long courseId,
            @RequestParam Long classSectionId,
            @RequestParam Long semesterId,
            @RequestParam Long teacherId,
            @RequestParam(defaultValue = "ACTIVE") String status,
            RedirectAttributes ra) {
        try {
            CourseAssignmentDto dto = new CourseAssignmentDto();
            dto.setCourseId(courseId);
            dto.setClassSectionId(classSectionId);
            dto.setSemesterId(semesterId);
            dto.setTeacherId(teacherId);
            dto.setStatus(status);
            courseAssignmentService.update(id, dto);
            ra.addFlashAttribute("successMsg", "Course assignment updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/course-assignments";
    }

    @PostMapping("/course-assignments/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteCourseAssignment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            courseAssignmentService.delete(id);
            ra.addFlashAttribute("successMsg", "Course assignment deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this course assignment because schedules reference it.");
        }
        return "redirect:/academics/course-assignments";
    }

    @GetMapping("/enrollments")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String enrollments(@RequestParam(required = false) Long semesterId, Model model) {
        model.addAttribute("enrollments", semesterId != null ? enrollmentService.findBySemester(semesterId) : enrollmentService.findAll());
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("classSections", classSectionService.findAll());
        model.addAttribute("semesters", semesterRepository.findAll());
        model.addAttribute("selectedSemesterId", semesterId);
        return "academic/enrollments";
    }

    @PostMapping("/enrollments")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createEnrollment(
            @RequestParam Long studentId,
            @RequestParam Long classSectionId,
            @RequestParam Long semesterId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate enrolledDate,
            @RequestParam(defaultValue = "ACTIVE") String status,
            RedirectAttributes ra) {
        try {
            EnrollmentDto dto = new EnrollmentDto();
            dto.setStudentId(studentId);
            dto.setClassSectionId(classSectionId);
            dto.setSemesterId(semesterId);
            dto.setEnrolledDate(enrolledDate);
            dto.setStatus(status);
            enrollmentService.create(dto);
            ra.addFlashAttribute("successMsg", "Enrollment created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create enrollment because it violates a constraint.");
        }
        return "redirect:/academics/enrollments";
    }

    @PostMapping("/enrollments/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateEnrollment(
            @PathVariable Long id,
            @RequestParam Long studentId,
            @RequestParam Long classSectionId,
            @RequestParam Long semesterId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate enrolledDate,
            @RequestParam(defaultValue = "ACTIVE") String status,
            RedirectAttributes ra) {
        try {
            EnrollmentDto dto = new EnrollmentDto();
            dto.setStudentId(studentId);
            dto.setClassSectionId(classSectionId);
            dto.setSemesterId(semesterId);
            dto.setEnrolledDate(enrolledDate);
            dto.setStatus(status);
            enrollmentService.update(id, dto);
            ra.addFlashAttribute("successMsg", "Enrollment updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/enrollments";
    }

    @PostMapping("/enrollments/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteEnrollment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            enrollmentService.delete(id);
            ra.addFlashAttribute("successMsg", "Enrollment deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this enrollment because other records reference it.");
        }
        return "redirect:/academics/enrollments";
    }

    @GetMapping("/schedules")
    @PreAuthorize("hasAuthority('ACADEMIC_VIEW')")
    public String schedules(@RequestParam(required = false) Long courseAssignmentId, Model model) {
        model.addAttribute("schedules", courseAssignmentId != null ? classScheduleService.findByCourseAssignment(courseAssignmentId) : classScheduleService.findAll());
        model.addAttribute("courseAssignments", courseAssignmentService.findAll());
        model.addAttribute("rooms", roomRepository.findAll());
        model.addAttribute("selectedCourseAssignmentId", courseAssignmentId);
        return "academic/schedules";
    }

    @PostMapping("/schedules")
    @PreAuthorize("hasAuthority('ACADEMIC_CREATE')")
    public String createSchedule(
            @RequestParam Long courseAssignmentId,
            @RequestParam Long roomId,
            @RequestParam Byte dayOfWeek,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime startTime,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime endTime,
            RedirectAttributes ra) {
        try {
            ClassScheduleDto dto = new ClassScheduleDto();
            dto.setCourseAssignmentId(courseAssignmentId);
            dto.setRoomId(roomId);
            dto.setDayOfWeek(dayOfWeek);
            dto.setStartTime(startTime);
            dto.setEndTime(endTime);
            classScheduleService.create(dto);
            ra.addFlashAttribute("successMsg", "Schedule created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create schedule because it violates a constraint.");
        }
        return "redirect:/academics/schedules";
    }

    @PostMapping("/schedules/{id}/update")
    @PreAuthorize("hasAuthority('ACADEMIC_EDIT')")
    public String updateSchedule(
            @PathVariable Long id,
            @RequestParam Long courseAssignmentId,
            @RequestParam Long roomId,
            @RequestParam Byte dayOfWeek,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime startTime,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime endTime,
            RedirectAttributes ra) {
        try {
            ClassScheduleDto dto = new ClassScheduleDto();
            dto.setCourseAssignmentId(courseAssignmentId);
            dto.setRoomId(roomId);
            dto.setDayOfWeek(dayOfWeek);
            dto.setStartTime(startTime);
            dto.setEndTime(endTime);
            classScheduleService.update(id, dto);
            ra.addFlashAttribute("successMsg", "Schedule updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/academics/schedules";
    }

    @PostMapping("/schedules/{id}/delete")
    @PreAuthorize("hasAuthority('ACADEMIC_DELETE')")
    public String deleteSchedule(@PathVariable Long id, RedirectAttributes ra) {
        try {
            classScheduleService.delete(id);
            ra.addFlashAttribute("successMsg", "Schedule deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete this schedule because other records reference it.");
        }
        return "redirect:/academics/schedules";
    }

    private Long toLong(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return Long.valueOf(value);
    }
}