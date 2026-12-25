package myjava.university_management_system.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import myjava.university_management_system.enums.DegreeLevel;
import myjava.university_management_system.enums.DepartmentType;

public final class AcademicDtos {
    private AcademicDtos() {
    }

    public record DepartmentRequest(
            @NotBlank(message = "Department code is required.")
            @Size(max = 30)
            String departmentCode,

            @NotBlank(message = "Department name is required.")
            @Size(max = 150)
            String departmentName,

            @NotNull(message = "Department type is required.")
            DepartmentType departmentType,

            @Size(max = 300)
            String description
    ) {
    }

    public record ProgramRequest(
            @NotNull(message = "Department is required.")
            Long departmentId,

            @NotBlank(message = "Program code is required.")
            @Size(max = 30)
            String programCode,

            @NotBlank(message = "Program name is required.")
            @Size(max = 150)
            String programName,

            @NotNull(message = "Degree level is required.")
            DegreeLevel degreeLevel,

            @Min(value = 1, message = "Duration must be between 1 and 8 years.")
            @Max(value = 8, message = "Duration must be between 1 and 8 years.")
            int durationYears,

            @Size(max = 300)
            String description
    ) {
    }

    public record ProgramRow(
            Long programId,
            String programCode,
            String programName,
            String departmentName,
            DegreeLevel degreeLevel,
            Byte durationYears,
            boolean active
    ) {
    }
}
