package myjava.university_management_system.dto.parent;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.model.people.Parent;

public class ParentFormDto {

    private Long parentId;

    @Size(max = 30, message = "Code must be 30 characters or fewer.")
    private String parentCode;

    @NotBlank(message = "Full name is required.")
    @Size(max = 150, message = "Full name must be 150 characters or fewer.")
    private String fullName;

    private Gender gender;

    @Size(max = 30, message = "Phone must be 30 characters or fewer.")
    private String phone;

    @Email(message = "Enter a valid email address.")
    @Size(max = 150, message = "Email must be 150 characters or fewer.")
    private String email;

    @Size(max = 120, message = "Occupation must be 120 characters or fewer.")
    private String occupation;

    @Size(max = 350, message = "Address must be 350 characters or fewer.")
    private String address;

    private String status = "ACTIVE";

    public static ParentFormDto fromEntity(Parent p) {
        ParentFormDto dto = new ParentFormDto();
        dto.setParentId(p.getParentId());
        dto.setParentCode(p.getParentCode());
        dto.setFullName(p.getFullName());
        dto.setGender(p.getGender());
        dto.setPhone(p.getPhone());
        dto.setEmail(p.getEmail());
        dto.setOccupation(p.getOccupation());
        dto.setAddress(p.getAddress());
        dto.setStatus(p.getStatus());
        return dto;
    }

    public Long getParentId() { return parentId; }
    public void setParentId(Long parentId) { this.parentId = parentId; }
    public String getParentCode() { return parentCode; }
    public void setParentCode(String parentCode) { this.parentCode = parentCode; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
