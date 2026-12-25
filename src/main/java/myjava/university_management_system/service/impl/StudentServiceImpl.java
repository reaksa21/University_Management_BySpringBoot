package myjava.university_management_system.service.impl;

import java.time.LocalDate;
import java.util.List;
import myjava.university_management_system.dto.StudentDtos.StudentForm;
import myjava.university_management_system.dto.StudentDtos.StudentRow;
import myjava.university_management_system.enums.StudentStatus;
import myjava.university_management_system.model.academic.Program;
import myjava.university_management_system.model.people.Student;
import myjava.university_management_system.repository.ProgramRepository;
import myjava.university_management_system.repository.StudentRepository;
import myjava.university_management_system.service.PhotoStorageService;
import myjava.university_management_system.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ProgramRepository programRepository;
    private final PhotoStorageService photoStorageService;

    public StudentServiceImpl(StudentRepository studentRepository,
                              ProgramRepository programRepository,
                              PhotoStorageService photoStorageService) {
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
        this.photoStorageService = photoStorageService;
    }

    @Override
    public Page<StudentRow> findAll(Pageable pageable) {
        return search("", pageable);
    }

    @Override
    public Page<StudentRow> search(String query, Pageable pageable) {
        String clean = query == null ? "" : query.trim();
        return studentRepository.search(clean, pageable).map(this::toRow);
    }

    @Override
    public StudentRow findById(Long id) {
        return toRow(requireStudent(id));
    }

    @Override
    public String previewNextCode() {
        int year = LocalDate.now().getYear();
        String prefix = "STU-" + year + "-";
        int maxSeq = 0;
        List<String> codes = studentRepository.findAllStudentCodes();
        for (String code : codes) {
            if (code == null) {
                continue;
            }
            String normalized = code.trim().toUpperCase();
            if (normalized.startsWith(prefix)) {
                String suffix = normalized.substring(prefix.length());
                if (suffix.matches("\\d+")) {
                    try {
                        int num = Integer.parseInt(suffix);
                        if (num > maxSeq) {
                            maxSeq = num;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }
        return String.format("%s%03d", prefix, maxSeq + 1);
    }

    @Override
    public StudentForm loadForm(Long id) {
        Student s = requireStudent(id);
        StudentForm form = new StudentForm();
        form.setStudentCode(s.getStudentCode());
        form.setProgramId(s.getProgram().getProgramId());
        form.setCurrentYearLevel(s.getCurrentYearLevel().intValue());
        form.setBatchName(s.getBatchName());
        form.setFullName(s.getFullName());
        form.setFullNameKh(s.getFullNameKh());
        form.setGender(s.getGender());
        form.setDateOfBirth(s.getDateOfBirth());
        form.setPhone(s.getPhone());
        form.setEmail(s.getEmail());
        form.setAddress(s.getAddress());
        form.setEnrollmentDate(s.getEnrollmentDate());
        form.setStatus(s.getStatus());
        form.setPhotoPath(s.getPhotoPath());
        return form;
    }

    @Override
    @Transactional
    public StudentRow create(StudentForm req) {
        return create(req, null);
    }

    @Override
    @Transactional
    public StudentRow create(StudentForm req, MultipartFile photo) {
        Program program = requireProgram(req.getProgramId());
        if (!program.isActive()) {
            throw new IllegalArgumentException("Selected program is inactive and cannot accept new students.");
        }
        validateStudentDetails(req, program);

        String code = previewNextCode();
        while (studentRepository.existsByStudentCodeIgnoreCase(code)) {
            int lastDash = code.lastIndexOf('-');
            String prefix = code.substring(0, lastDash + 1);
            int next = Integer.parseInt(code.substring(lastDash + 1)) + 1;
            code = String.format("%s%03d", prefix, next);
        }

        Student student = new Student(
                code,
                program,
                req.getFullName().trim(),
                req.getGender(),
                req.getDateOfBirth(),
                req.getEnrollmentDate()
        );
        applyOptionalFields(student, req, StudentStatus.ACTIVE);

        String savedPhotoPath = null;
        if (photo != null && !photo.isEmpty()) {
            savedPhotoPath = photoStorageService.savePhoto(photo, "students");
            student.setPhotoPath(savedPhotoPath);
        }

        try {
            return toRow(studentRepository.save(student));
        } catch (RuntimeException ex) {
            if (savedPhotoPath != null) {
                photoStorageService.deletePhotoIfExists(savedPhotoPath);
            }
            throw ex;
        }
    }

    @Override
    @Transactional
    public StudentRow update(Long id, StudentForm req) {
        return update(id, req, null);
    }

    @Override
    @Transactional
    public StudentRow update(Long id, StudentForm req, MultipartFile photo) {
        Student student = requireStudent(id);
        Program program = requireProgram(req.getProgramId());

        boolean changingProgram = !program.getProgramId().equals(student.getProgram().getProgramId());
        if (changingProgram && !program.isActive()) {
            throw new IllegalArgumentException("Selected program is inactive and cannot be newly assigned.");
        }
        validateStudentDetails(req, program);

        student.setProgram(program);
        student.setFullName(req.getFullName().trim());
        student.setGender(req.getGender());
        student.setDateOfBirth(req.getDateOfBirth());
        student.setEnrollmentDate(req.getEnrollmentDate());
        applyOptionalFields(student, req, student.getStatus());

        if (photo != null && !photo.isEmpty()) {
            String oldPath = student.getPhotoPath();
            String newPath = photoStorageService.savePhoto(photo, "students");
            student.setPhotoPath(newPath);
            photoStorageService.deletePhotoIfExists(oldPath);
        }

        return toRow(studentRepository.save(student));
    }

    @Override
    @Transactional
    public void deactivate(Long id) {
        Student student = requireStudent(id);
        student.setStatus(StudentStatus.SUSPENDED);
    }

    @Override
    @Transactional
    public void promote(Long id) {
        Student student = requireStudent(id);
        student.promoteToNextYear();
    }

    private void validateStudentDetails(StudentForm req, Program program) {
        if (req.getFullName() == null || req.getFullName().isBlank()) {
            throw new IllegalArgumentException("Full name is required.");
        }
        if (req.getGender() == null) {
            throw new IllegalArgumentException("Gender is required.");
        }
        if (req.getDateOfBirth() == null) {
            throw new IllegalArgumentException("Date of birth is required.");
        }
        if (req.getDateOfBirth().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future.");
        }
        if (req.getEnrollmentDate() == null) {
            throw new IllegalArgumentException("Enrollment date is required.");
        }
        if (req.getEnrollmentDate().isBefore(req.getDateOfBirth())) {
            throw new IllegalArgumentException("Enrollment date cannot be earlier than date of birth.");
        }
        byte maxYears = program.getDurationYears();
        Integer yearLevel = req.getCurrentYearLevel();
        if (yearLevel == null || yearLevel < 1 || yearLevel > maxYears) {
            throw new IllegalArgumentException(
                    "Year level must be between 1 and " + maxYears + " for program " + program.getProgramCode() + ".");
        }
    }

    private void applyOptionalFields(Student student, StudentForm req, StudentStatus fallbackStatus) {
        student.setCurrentYearLevel(req.getCurrentYearLevel().byteValue());
        student.setBatchName(blankToNull(req.getBatchName()));
        student.setFullNameKh(blankToNull(req.getFullNameKh()));
        student.setPhone(blankToNull(req.getPhone()));
        student.setEmail(blankToNull(req.getEmail()));
        student.setAddress(blankToNull(req.getAddress()));
        student.setStatus(req.getStatus() != null ? req.getStatus() : fallbackStatus);
    }

    private Program requireProgram(Long programId) {
        if (programId == null) {
            throw new IllegalArgumentException("Program is required.");
        }
        return programRepository.findById(programId)
                .orElseThrow(() -> new IllegalArgumentException("Selected program not found."));
    }

    private Student requireStudent(Long id) {
        return studentRepository.findByIdWithProgram(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }

    private StudentRow toRow(Student s) {
        return new StudentRow(
                s.getStudentId(),
                s.getStudentCode(),
                s.getFullName(),
                s.getFullNameKh(),
                s.getProgram().getProgramCode(),
                s.getProgram().getProgramName(),
                s.getCurrentYearLevel(),
                s.getGender(),
                s.getPhone(),
                s.getStatus(),
                s.getPhotoPath()
        );
    }
}
