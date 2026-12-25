package myjava.university_management_system.service.impl;

import java.math.BigDecimal;
import java.util.List;
import myjava.university_management_system.dto.teacher.TeacherFormDto;
import myjava.university_management_system.dto.teacher.TeacherListDto;
import myjava.university_management_system.enums.ContractType;
import myjava.university_management_system.enums.CurrencyCode;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.enums.EmployeeType;
import myjava.university_management_system.model.academic.Department;
import myjava.university_management_system.model.people.Employee;
import myjava.university_management_system.model.people.Teacher;
import myjava.university_management_system.repository.DepartmentRepository;
import myjava.university_management_system.repository.EmployeeRepository;
import myjava.university_management_system.repository.TeacherRepository;
import myjava.university_management_system.service.PhotoStorageService;
import myjava.university_management_system.service.TeacherService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional(readOnly = true)
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PhotoStorageService photoStorageService;

    public TeacherServiceImpl(TeacherRepository teacherRepository,
                              EmployeeRepository employeeRepository,
                              DepartmentRepository departmentRepository,
                              PhotoStorageService photoStorageService) {
        this.teacherRepository = teacherRepository;
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.photoStorageService = photoStorageService;
    }

    @Override
    public Page<TeacherListDto> search(String q, int page, int size) {
        String term = (q == null) ? "" : q.trim();
        PageRequest pageable = PageRequest.of(Math.max(page, 0), size, Sort.by(Sort.Direction.DESC, "teacherId"));
        return teacherRepository.search(term, pageable).map(TeacherListDto::fromEntity);
    }

    @Override
    public TeacherFormDto getFormById(Long teacherId) {
        Teacher teacher = teacherRepository.findByIdWithDetails(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found: " + teacherId));
        return TeacherFormDto.fromEntity(teacher);
    }

    @Override
    public List<Department> findAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public List<Employee> findUnlinkedEmployees() {
        return employeeRepository.findUnlinkedEmployees();
    }

    @Override
    public String previewNextTeacherCode() {
        return generateNextCode("TCH-", teacherRepository.findAllTeacherCodes());
    }

    @Override
    public String previewNextEmployeeCode() {
        return generateNextCode("EMP-", employeeRepository.findAllEmployeeCodes());
    }

    @Override
    @Transactional
    public Long create(TeacherFormDto form, MultipartFile photo) {
        String teacherCode = generateNextCode("TCH-", teacherRepository.findAllTeacherCodes());
        while (teacherRepository.existsByTeacherCodeIgnoreCase(teacherCode)) {
            int next = Integer.parseInt(teacherCode.substring(4)) + 1;
            teacherCode = String.format("TCH-%03d", next);
        }

        Employee employee;
        if ("EXISTING".equalsIgnoreCase(form.getMode())) {
            if (form.getExistingEmployeeId() == null) {
                throw new IllegalArgumentException("Please select an existing employee.");
            }
            if (teacherRepository.existsByEmployee_EmployeeId(form.getExistingEmployeeId())) {
                throw new IllegalArgumentException("That employee is already assigned as a teacher.");
            }
            employee = employeeRepository.findById(form.getExistingEmployeeId())
                    .orElseThrow(() -> new IllegalArgumentException("Selected employee not found."));

            if (photo != null && !photo.isEmpty()) {
                String oldPath = employee.getPhotoPath();
                employee.setPhotoPath(photoStorageService.savePhoto(photo, "teachers"));
                photoStorageService.deletePhotoIfExists(oldPath);
                employee = employeeRepository.save(employee);
            }
        } else {
            if (form.getDepartmentId() == null) {
                throw new IllegalArgumentException("Department is required.");
            }
            if (form.getHireDate() == null) {
                throw new IllegalArgumentException("Hire date is required.");
            }
            Department department = departmentRepository.findById(form.getDepartmentId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found."));

            String fullName = requireText(form.getFullName(), "Full name is required.");
            String jobTitle = requireText(form.getJobTitle(), "Job title is required.");

            String empCode = generateNextCode("EMP-", employeeRepository.findAllEmployeeCodes());
            while (employeeRepository.existsByEmployeeCodeIgnoreCase(empCode)) {
                int next = Integer.parseInt(empCode.substring(4)) + 1;
                empCode = String.format("EMP-%03d", next);
            }

            BigDecimal salary = form.getBaseSalary() == null ? BigDecimal.ZERO : form.getBaseSalary();
            employee = new Employee(
                    empCode,
                    department,
                    fullName,
                    form.getGender(),
                    jobTitle,
                    EmployeeType.FACULTY,
                    form.getHireDate(),
                    salary
            );
            employee.setFullNameKh(trimToNull(form.getFullNameKh()));
            employee.setPhone(trimToNull(form.getPhone()));
            employee.setEmail(trimToNull(form.getEmail()));
            employee.setAddress(trimToNull(form.getAddress()));
            employee.setContractType(form.getContractType() == null ? ContractType.FULL_TIME : form.getContractType());
            employee.setSalaryCurrency(form.getSalaryCurrency() == null ? CurrencyCode.USD : form.getSalaryCurrency());
            employee.setStatus(form.getStatus() == null ? EmployeeStatus.ACTIVE : form.getStatus());

            if (photo != null && !photo.isEmpty()) {
                employee.setPhotoPath(photoStorageService.savePhoto(photo, "teachers"));
            }
            employee = employeeRepository.save(employee);
        }

        Teacher teacher = new Teacher(
                teacherCode,
                employee,
                trimToNull(form.getQualification()),
                trimToNull(form.getSpecialization())
        );
        teacher.setAcademicRank(trimToNull(form.getAcademicRank()));
        teacher.setStatus(form.getStatus() == null ? EmployeeStatus.ACTIVE : form.getStatus());

        return teacherRepository.save(teacher).getTeacherId();
    }

    @Override
    @Transactional
    public void update(Long teacherId, TeacherFormDto form, MultipartFile photo) {
        Teacher teacher = teacherRepository.findByIdWithDetails(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found: " + teacherId));

        Employee employee = teacher.getEmployee();
        if (form.getDepartmentId() == null) {
            throw new IllegalArgumentException("Department is required.");
        }
        Department department = departmentRepository.findById(form.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found."));

        employee.setDepartment(department);
        employee.setFullName(requireText(form.getFullName(), "Full name is required."));
        employee.setFullNameKh(trimToNull(form.getFullNameKh()));
        employee.setGender(form.getGender());
        employee.setPhone(trimToNull(form.getPhone()));
        employee.setEmail(trimToNull(form.getEmail()));
        employee.setAddress(trimToNull(form.getAddress()));
        employee.setJobTitle(requireText(form.getJobTitle(), "Job title is required."));
        employee.setContractType(form.getContractType() == null ? ContractType.FULL_TIME : form.getContractType());
        employee.changeBaseSalary(form.getBaseSalary() == null ? BigDecimal.ZERO : form.getBaseSalary());
        employee.setSalaryCurrency(form.getSalaryCurrency() == null ? CurrencyCode.USD : form.getSalaryCurrency());
        if (form.getStatus() != null) {
            employee.setStatus(form.getStatus());
            teacher.setStatus(form.getStatus());
        }

        if (photo != null && !photo.isEmpty()) {
            String oldPath = employee.getPhotoPath();
            employee.setPhotoPath(photoStorageService.savePhoto(photo, "teachers"));
            photoStorageService.deletePhotoIfExists(oldPath);
        }

        teacher.setQualification(trimToNull(form.getQualification()));
        teacher.setSpecialization(trimToNull(form.getSpecialization()));
        teacher.setAcademicRank(trimToNull(form.getAcademicRank()));

        employeeRepository.save(employee);
        teacherRepository.save(teacher);
    }

    @Override
    @Transactional
    public void toggleStatus(Long teacherId) {
        Teacher teacher = teacherRepository.findByIdWithDetails(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found: " + teacherId));
        EmployeeStatus nextStatus = (teacher.getStatus() == EmployeeStatus.ACTIVE)
                ? EmployeeStatus.INACTIVE
                : EmployeeStatus.ACTIVE;
        teacher.setStatus(nextStatus);
        teacher.getEmployee().setStatus(nextStatus);
        employeeRepository.save(teacher.getEmployee());
        teacherRepository.save(teacher);
    }

    private String generateNextCode(String prefix, List<String> existingCodes) {
        int max = 0;
        for (String code : existingCodes) {
            if (code != null && code.toUpperCase().startsWith(prefix)) {
                try {
                    int n = Integer.parseInt(code.substring(prefix.length()));
                    if (n > max) {
                        max = n;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("%s%03d", prefix, max + 1);
    }

    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    private String trimToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
