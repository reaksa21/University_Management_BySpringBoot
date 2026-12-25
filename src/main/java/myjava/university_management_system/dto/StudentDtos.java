package myjava.university_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.enums.StudentStatus;
import org.springframework.format.annotation.DateTimeFormat;

public final class StudentDtos {

    private StudentDtos() {
    }

    public static class StudentForm {

        @Size(max = 30, message = "Student code must be 30 characters or fewer.")
        private String studentCode;

        @NotNull(message = "Program is required.")
        private Long programId;

        @NotNull(message = "Year level is required.")
        @Min(value = 1, message = "Year level must be at least 1.")
        @Max(value = 8, message = "Year level cannot exceed 8.")
        private Integer currentYearLevel = 1;

        @Size(max = 40, message = "Batch name must be 40 characters or fewer.")
        private String batchName;

        @NotBlank(message = "Full name is required.")
        @Size(max = 150, message = "Full name must be 150 characters or fewer.")
        private String fullName;

        @Size(max = 150, message = "Khmer name must be 150 characters or fewer.")
        private String fullNameKh;

        @NotNull(message = "Gender is required.")
        private Gender gender;

        @NotNull(message = "Date of birth is required.")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        private LocalDate dateOfBirth;

        @Size(max = 30, message = "Phone must be 30 characters or fewer.")
        private String phone;

        @Email(message = "Enter a valid email address.")
        @Size(max = 150, message = "Email must be 150 characters or fewer.")
        private String email;

        @Size(max = 350, message = "Address must be 350 characters or fewer.")
        private String address;

        @NotNull(message = "Enrollment date is required.")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        private LocalDate enrollmentDate;

        @NotNull(message = "Status is required.")
        private StudentStatus status = StudentStatus.ACTIVE;

        @Size(max = 300, message = "Photo path must be 300 characters or fewer.")
        private String photoPath;

        public String getStudentCode() { return studentCode; }
        public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
        public Long getProgramId() { return programId; }
        public void setProgramId(Long programId) { this.programId = programId; }
        public Integer getCurrentYearLevel() { return currentYearLevel; }
        public void setCurrentYearLevel(Integer currentYearLevel) { this.currentYearLevel = currentYearLevel; }
        public String getBatchName() { return batchName; }
        public void setBatchName(String batchName) { this.batchName = batchName; }
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public String getFullNameKh() { return fullNameKh; }
        public void setFullNameKh(String fullNameKh) { this.fullNameKh = fullNameKh; }
        public Gender getGender() { return gender; }
        public void setGender(Gender gender) { this.gender = gender; }
        public LocalDate getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public LocalDate getEnrollmentDate() { return enrollmentDate; }
        public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
        public StudentStatus getStatus() { return status; }
        public void setStatus(StudentStatus status) { this.status = status; }
        public String getPhotoPath() { return photoPath; }
        public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
    }

    public record StudentRow(
            Long studentId,
            String studentCode,
            String fullName,
            String fullNameKh,
            String programCode,
            String programName,
            Byte currentYearLevel,
            Gender gender,
            String phone,
            StudentStatus status,
            String photoPath
    ) {
        // Backwards-compatible constructor if any other class calls the 10-arg signature
        public StudentRow(
                Long studentId,
                String studentCode,
                String fullName,
                String fullNameKh,
                String programCode,
                String programName,
                Byte currentYearLevel,
                Gender gender,
                String phone,
                StudentStatus status
        ) {
            this(studentId, studentCode, fullName, fullNameKh, programCode, programName,
                 currentYearLevel, gender, phone, status, null);
        }
    }
}
