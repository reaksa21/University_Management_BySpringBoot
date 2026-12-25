package myjava.university_management_system.service.impl;

import java.util.List;
import myjava.university_management_system.dto.AcademicDtos.DepartmentRequest;
import myjava.university_management_system.dto.AcademicDtos.ProgramRequest;
import myjava.university_management_system.dto.AcademicDtos.ProgramRow;
import myjava.university_management_system.model.academic.Department;
import myjava.university_management_system.model.academic.Program;
import myjava.university_management_system.repository.DepartmentRepository;
import myjava.university_management_system.repository.ProgramRepository;
import myjava.university_management_system.repository.StudentRepository;
import myjava.university_management_system.service.AcademicService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AcademicServiceImpl implements AcademicService {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final StudentRepository studentRepository;

    public AcademicServiceImpl(DepartmentRepository departmentRepository,
                               ProgramRepository programRepository,
                               StudentRepository studentRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Department> findAllDepartments() {
        return departmentRepository.findAllByOrderByDepartmentCodeAsc();
    }

    @Override
    public List<Department> findActiveDepartments() {
        return departmentRepository.findByActiveTrueOrderByDepartmentNameAsc();
    }

    @Override
    public List<ProgramRow> findAllPrograms() {
        return programRepository.findAllWithDepartment().stream()
                .map(p -> new ProgramRow(
                        p.getProgramId(), p.getProgramCode(), p.getProgramName(),
                        p.getDepartment().getDepartmentName(), p.getDegreeLevel(),
                        p.getDurationYears(), p.isActive()))
                .toList();
    }

    @Override
    public List<ProgramRow> findActivePrograms() {
        return programRepository.findAllActiveWithDepartment().stream()
                .map(p -> new ProgramRow(
                        p.getProgramId(), p.getProgramCode(), p.getProgramName(),
                        p.getDepartment().getDepartmentName(), p.getDegreeLevel(),
                        p.getDurationYears(), p.isActive()))
                .toList();
    }

    @Override
    @Transactional
    public void createDepartment(DepartmentRequest req) {
        if (req.departmentCode() == null || req.departmentCode().isBlank()) {
            throw new IllegalArgumentException("Department code is required.");
        }
        if (req.departmentName() == null || req.departmentName().isBlank()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        if (req.departmentType() == null) {
            throw new IllegalArgumentException("Department type is required.");
        }
        String cleanCode = req.departmentCode().trim().toUpperCase();
        if (departmentRepository.existsByDepartmentCodeIgnoreCase(cleanCode)) {
            throw new IllegalArgumentException("Department code already exists: " + cleanCode);
        }
        Department dept = new Department(cleanCode, req.departmentName().trim(), req.departmentType());
        dept.setDescription(blankToNull(req.description()));
        departmentRepository.save(dept);
    }

    @Override
    @Transactional
    public void toggleDepartment(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department not found."));
        dept.setActive(!dept.isActive());
    }

    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department not found."));
        long programCount = programRepository.countByDepartment_DepartmentId(id);
        if (programCount > 0) {
            throw new IllegalStateException(
                    "Cannot delete department '" + dept.getDepartmentCode()
                            + "' because " + programCount + " program(s) belong to it. Disable it instead.");
        }
        departmentRepository.delete(dept);
        departmentRepository.flush();
    }

    @Override
    @Transactional
    public void createProgram(ProgramRequest req) {
        if (req.departmentId() == null) {
            throw new IllegalArgumentException("Department is required.");
        }
        if (req.programCode() == null || req.programCode().isBlank()) {
            throw new IllegalArgumentException("Program code is required.");
        }
        if (req.programName() == null || req.programName().isBlank()) {
            throw new IllegalArgumentException("Program name is required.");
        }
        if (req.degreeLevel() == null) {
            throw new IllegalArgumentException("Degree level is required.");
        }
        if (req.durationYears() < 1 || req.durationYears() > 8) {
            throw new IllegalArgumentException("Duration years must be between 1 and 8.");
        }
        String cleanCode = req.programCode().trim().toUpperCase();
        if (programRepository.existsByProgramCodeIgnoreCase(cleanCode)) {
            throw new IllegalArgumentException("Program code already exists: " + cleanCode);
        }
        Department dept = departmentRepository.findById(req.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Selected department not found."));
        if (!dept.isActive()) {
            throw new IllegalArgumentException("Cannot create a program under an inactive department.");
        }
        Program prog = new Program(dept, cleanCode, req.programName().trim(),
                req.degreeLevel(), (byte) req.durationYears());
        prog.setDescription(blankToNull(req.description()));
        programRepository.save(prog);
    }

    @Override
    @Transactional
    public void toggleProgram(Long id) {
        Program prog = programRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Program not found."));
        prog.setActive(!prog.isActive());
    }

    @Override
    @Transactional
    public void deleteProgram(Long id) {
        Program prog = programRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Program not found."));
        long studentCount = studentRepository.countByProgram_ProgramId(id);
        if (studentCount > 0) {
            throw new IllegalStateException(
                    "Cannot delete program '" + prog.getProgramCode()
                            + "' because " + studentCount + " student(s) are assigned to it. Disable it instead.");
        }
        programRepository.delete(prog);
        programRepository.flush();
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
