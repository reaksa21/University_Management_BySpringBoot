package myjava.university_management_system.model.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "permissions", schema = "dbo")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "permission_id")
    private Long permissionId;

    @Column(name = "module_code", nullable = false, unique = true, length = 40)
    private String moduleCode;

    @Column(name = "module_name", nullable = false, length = 100)
    private String moduleName;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    protected Permission() {
    }

    public Long getPermissionId() { return permissionId; }
    public String getModuleCode() { return moduleCode; }
    public String getModuleName() { return moduleName; }
    public int getSortOrder() { return sortOrder; }
}
