package myjava.university_management_system.model.people;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.model.base.PersonEntity;

@Entity
@Table(name = "parents", schema = "dbo")
public class Parent extends PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "parent_id")
    private Long parentId;

    @Column(name = "parent_code", nullable = false, unique = true, length = 30)
    private String parentCode;

    @Column(name = "occupation", length = 120)
    private String occupation;

    @Column(name = "status", nullable = false, length = 20)
    private String status = "ACTIVE";

    protected Parent() {
    }

    public Parent(String parentCode, String fullName, Gender gender, String phone, String occupation) {
        super(fullName, gender, phone, null, null);
        this.parentCode = parentCode.trim().toUpperCase();
        this.occupation = occupation;
    }

    @Override
    public String getPersonCode() {
        return parentCode;
    }

    @Override
    public String getRoleLabel() {
        return "Parent";
    }

    public Long getParentId() { return parentId; }
    public String getParentCode() { return parentCode; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
