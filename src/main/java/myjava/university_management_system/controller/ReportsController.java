package myjava.university_management_system.controller;

import myjava.university_management_system.model.attendance.StudentAttendance;
import myjava.university_management_system.model.finance.TuitionInvoice;
import myjava.university_management_system.model.finance.TuitionPayment;
import myjava.university_management_system.model.payroll.PayrollItem;
import myjava.university_management_system.repository.AcademicYearRepository;
import myjava.university_management_system.repository.ClassSectionRepository;
import myjava.university_management_system.repository.CourseFinalGradeRepository;
import myjava.university_management_system.repository.CourseRepository;
import myjava.university_management_system.repository.DepartmentRepository;
import myjava.university_management_system.repository.EmployeeRepository;
import myjava.university_management_system.repository.EnrollmentRepository;
import myjava.university_management_system.repository.PayrollItemRepository;
import myjava.university_management_system.repository.PayrollRunRepository;
import myjava.university_management_system.repository.ProgramRepository;
import myjava.university_management_system.repository.ScoreRepository;
import myjava.university_management_system.repository.SemesterRepository;
import myjava.university_management_system.repository.StudentAttendanceRepository;
import myjava.university_management_system.repository.StudentRepository;
import myjava.university_management_system.repository.TuitionInvoiceRepository;
import myjava.university_management_system.repository.TuitionPaymentRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/reports")
public class ReportsController {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ClassSectionRepository classSectionRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentAttendanceRepository attendanceRepository;
    private final ScoreRepository scoreRepository;
    private final CourseFinalGradeRepository finalGradeRepository;
    private final TuitionInvoiceRepository invoiceRepository;
    private final TuitionPaymentRepository paymentRepository;
    private final PayrollRunRepository payrollRunRepository;
    private final PayrollItemRepository payrollItemRepository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final AcademicYearRepository academicYearRepository;

    public ReportsController(StudentRepository studentRepository,
                             CourseRepository courseRepository,
                             ClassSectionRepository classSectionRepository,
                             EnrollmentRepository enrollmentRepository,
                             StudentAttendanceRepository attendanceRepository,
                             ScoreRepository scoreRepository,
                             CourseFinalGradeRepository finalGradeRepository,
                             TuitionInvoiceRepository invoiceRepository,
                             TuitionPaymentRepository paymentRepository,
                             PayrollRunRepository payrollRunRepository,
                             PayrollItemRepository payrollItemRepository,
                             EmployeeRepository employeeRepository,
                             DepartmentRepository departmentRepository,
                             ProgramRepository programRepository,
                             SemesterRepository semesterRepository,
                             AcademicYearRepository academicYearRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.classSectionRepository = classSectionRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.attendanceRepository = attendanceRepository;
        this.scoreRepository = scoreRepository;
        this.finalGradeRepository = finalGradeRepository;
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.payrollRunRepository = payrollRunRepository;
        this.payrollItemRepository = payrollItemRepository;
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.academicYearRepository = academicYearRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('REPORT_VIEW')")
    public String index(Model model) {
        List<StudentAttendance> attendances = attendanceRepository.findAll();
        List<TuitionInvoice> invoices = invoiceRepository.findAll();
        List<TuitionPayment> payments = paymentRepository.findAll();
        List<PayrollItem> payrollItems = payrollItemRepository.findAll();

        long present = attendances.stream().filter(a -> "PRESENT".equalsIgnoreCase(a.getStatus())).count();
        long absent = attendances.stream().filter(a -> "ABSENT".equalsIgnoreCase(a.getStatus())).count();
        long late = attendances.stream().filter(a -> "LATE".equalsIgnoreCase(a.getStatus())).count();
        long excused = attendances.stream().filter(a -> "EXCUSED".equalsIgnoreCase(a.getStatus())).count();

        BigDecimal billed = invoices.stream().map(TuitionInvoice::getNetDue).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal paid = payments.stream()
                .filter(p -> p.getEntryType() == null || !"REVERSAL".equalsIgnoreCase(p.getEntryType()))
                .map(TuitionPayment::getAmount).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal balance = billed.subtract(paid);
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            balance = BigDecimal.ZERO;
        }
        BigDecimal payrollTotal = payrollItems.stream().map(PayrollItem::getNetSalary).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("classSections", classSectionRepository.findAll());
        model.addAttribute("enrollments", enrollmentRepository.findAll());
        model.addAttribute("attendances", attendances);
        model.addAttribute("scores", scoreRepository.findAll());
        model.addAttribute("finalGrades", finalGradeRepository.findAll());
        model.addAttribute("invoices", invoices);
        model.addAttribute("payments", payments);
        model.addAttribute("payrollRuns", payrollRunRepository.findAll());
        model.addAttribute("payrollItems", payrollItems);
        model.addAttribute("employees", employeeRepository.findAllWithDepartment());
        model.addAttribute("departments", departmentRepository.findAll());
        model.addAttribute("programs", programRepository.findAll());
        model.addAttribute("semesters", semesterRepository.findAll());
        model.addAttribute("academicYears", academicYearRepository.findAll());

        model.addAttribute("presentCount", present);
        model.addAttribute("absentCount", absent);
        model.addAttribute("lateCount", late);
        model.addAttribute("excusedCount", excused);
        model.addAttribute("tuitionBilled", billed);
        model.addAttribute("tuitionPaid", paid);
        model.addAttribute("tuitionBalance", balance);
        model.addAttribute("payrollTotal", payrollTotal);
        return "reports/index";
    }
}