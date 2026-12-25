package myjava.university_management_system.dto.parent;

import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.model.people.Parent;

public record ParentListDto(
    Long parentId,
    String parentCode,
    String fullName,
    Gender gender,
    String phone,
    String email,
    String occupation,
    String status
) {
    public static ParentListDto fromEntity(Parent p) {
        return new ParentListDto(
            p.getParentId(),
            p.getParentCode(),
            p.getFullName(),
            p.getGender(),
            p.getPhone(),
            p.getEmail(),
            p.getOccupation(),
            p.getStatus()
        );
    }
}
