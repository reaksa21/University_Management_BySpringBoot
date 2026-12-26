package myjava.university_management_system.controller;

import myjava.university_management_system.dto.academic.AssessmentConfigDto;
import myjava.university_management_system.dto.academic.ScoreDto;
import myjava.university_management_system.repository.AssessmentTypeRepository;
import myjava.university_management_system.service.AssessmentConfigService;
import myjava.university_management_system.service.CourseAssignmentService;
import myjava.university_management_system.service.CourseFinalGradeService;
import myjava.university_management_system.service.EnrollmentService;
import myjava.university_management_system.service.ScoreService;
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

import java.math.BigDecimal;

@Controller
@RequestMapping("/scores")
public class ScoresController {

    private final AssessmentConfigService assessmentConfigService;
    private final ScoreService scoreService;
    private final CourseFinalGradeService courseFinalGradeService;
    private final CourseAssignmentService courseAssignmentService;
    private final EnrollmentService enrollmentService;
    private final AssessmentTypeRepository assessmentTypeRepository;

    public ScoresController(AssessmentConfigService assessmentConfigService,
                            ScoreService scoreService,
                            CourseFinalGradeService courseFinalGradeService,
                            CourseAssignmentService courseAssignmentService,
                            EnrollmentService enrollmentService,
                            AssessmentTypeRepository assessmentTypeRepository) {
        this.assessmentConfigService = assessmentConfigService;
        this.scoreService = scoreService;
        this.courseFinalGradeService = courseFinalGradeService;
        this.courseAssignmentService = courseAssignmentService;
        this.enrollmentService = enrollmentService;
        this.assessmentTypeRepository = assessmentTypeRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCORE_VIEW')")
    public String index(Model model) {
        model.addAttribute("assessmentConfigs", assessmentConfigService.findAll());
        model.addAttribute("scores", scoreService.findAll());
        model.addAttribute("finalGrades", courseFinalGradeService.findAll());
        model.addAttribute("courseAssignments", courseAssignmentService.findAll());
        model.addAttribute("assessmentTypes", assessmentTypeRepository.findAll());
        model.addAttribute("enrollments", enrollmentService.findAll());
        return "scores/index";
    }

    @PostMapping("/configs")
    @PreAuthorize("hasAuthority('SCORE_CREATE')")
    public String createConfig(@RequestParam Long courseAssignmentId,
                               @RequestParam Long assessmentTypeId,
                               @RequestParam BigDecimal weightPercent,
                               @RequestParam BigDecimal maxRawScore,
                               RedirectAttributes ra) {
        try {
            AssessmentConfigDto dto = new AssessmentConfigDto();
            dto.setCourseAssignmentId(courseAssignmentId);
            dto.setAssessmentTypeId(assessmentTypeId);
            dto.setWeightPercent(weightPercent);
            dto.setMaxRawScore(maxRawScore);
            assessmentConfigService.create(dto);
            ra.addFlashAttribute("successMsg", "Assessment config created.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not create assessment config because of a constraint.");
        }
        return "redirect:/scores";
    }

    @PostMapping("/configs/{id}/delete")
    @PreAuthorize("hasAuthority('SCORE_DELETE')")
    public String deleteConfig(@PathVariable Long id, RedirectAttributes ra) {
        try {
            assessmentConfigService.delete(id);
            ra.addFlashAttribute("successMsg", "Assessment config deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Cannot delete config because scores reference it.");
        }
        return "redirect:/scores";
    }

    @PostMapping("/entries")
    @PreAuthorize("hasAuthority('SCORE_CREATE')")
    public String createScore(@RequestParam Long enrollmentId,
                              @RequestParam Long assessmentConfigId,
                              @RequestParam BigDecimal rawScore,
                              @RequestParam(required = false) String remark,
                              RedirectAttributes ra) {
        try {
            ScoreDto dto = new ScoreDto();
            dto.setEnrollmentId(enrollmentId);
            dto.setAssessmentConfigId(assessmentConfigId);
            dto.setRawScore(rawScore);
            dto.setRemark(remark);
            dto.setGradedBy(1L);
            scoreService.create(dto);
            ra.addFlashAttribute("successMsg", "Score saved and weighted score calculated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMsg", "Could not save score because of a constraint.");
        }
        return "redirect:/scores";
    }

    @PostMapping("/entries/{id}/delete")
    @PreAuthorize("hasAuthority('SCORE_DELETE')")
    public String deleteScore(@PathVariable Long id, RedirectAttributes ra) {
        try {
            scoreService.delete(id);
            ra.addFlashAttribute("successMsg", "Score deleted.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/scores";
    }

    @PostMapping("/final-grades/calculate")
    @PreAuthorize("hasAuthority('SCORE_APPROVE')")
    public String calculateFinal(@RequestParam Long enrollmentId,
                                 @RequestParam Long courseAssignmentId,
                                 RedirectAttributes ra) {
        try {
            courseFinalGradeService.calculateAndSave(enrollmentId, courseAssignmentId);
            ra.addFlashAttribute("successMsg", "Final grade calculated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/scores";
    }

    @PostMapping("/final-grades/{id}/publish")
    @PreAuthorize("hasAuthority('SCORE_APPROVE')")
    public String togglePublish(@PathVariable Long id, RedirectAttributes ra) {
        try {
            courseFinalGradeService.togglePublish(id);
            ra.addFlashAttribute("successMsg", "Final grade publish status updated.");
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("errorMsg", ex.getMessage());
        }
        return "redirect:/scores";
    }
}