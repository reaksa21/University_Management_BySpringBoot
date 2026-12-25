package myjava.university_management_system.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import myjava.university_management_system.enums.DataScope;

public final class RoleDtos {

    private RoleDtos() {}

    public record RoleRow(
        Long roleId,
        String roleCode,
        String roleName,
        String description,
        boolean systemRole,
        long userCount,
        long activeModuleCount
    ) {}

    public static class RoleForm {
        @NotBlank(message = "Role code is required.")
        @Size(min = 2, max = 30)
        @Pattern(regexp = "^[A-Za-z][A-Za-z0-9_]*$", message = "Start with a letter; use only letters, digits, or underscores.")
        private String roleCode;

        @NotBlank(message = "Role name is required.")
        @Size(max = 80)
        private String roleName;

        @Size(max = 250)
        private String description;

        public String getRoleCode() { return roleCode; }
        public void setRoleCode(String roleCode) { this.roleCode = roleCode; }
        public String getRoleName() { return roleName; }
        public void setRoleName(String roleName) { this.roleName = roleName; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class RolePermissionRow {
        private Long permissionId;
        private String moduleCode;
        private String moduleName;
        private boolean canView;
        private boolean canCreate;
        private boolean canEdit;
        private boolean canDelete;
        private boolean canApprove;
        private boolean canExport;
        private DataScope dataScope = DataScope.NONE;

        public Long getPermissionId() { return permissionId; }
        public void setPermissionId(Long permissionId) { this.permissionId = permissionId; }
        public String getModuleCode() { return moduleCode; }
        public void setModuleCode(String moduleCode) { this.moduleCode = moduleCode; }
        public String getModuleName() { return moduleName; }
        public void setModuleName(String moduleName) { this.moduleName = moduleName; }
        public boolean isCanView() { return canView; }
        public void setCanView(boolean canView) { this.canView = canView; }
        public boolean isCanCreate() { return canCreate; }
        public void setCanCreate(boolean canCreate) { this.canCreate = canCreate; }
        public boolean isCanEdit() { return canEdit; }
        public void setCanEdit(boolean canEdit) { this.canEdit = canEdit; }
        public boolean isCanDelete() { return canDelete; }
        public void setCanDelete(boolean canDelete) { this.canDelete = canDelete; }
        public boolean isCanApprove() { return canApprove; }
        public void setCanApprove(boolean canApprove) { this.canApprove = canApprove; }
        public boolean isCanExport() { return canExport; }
        public void setCanExport(boolean canExport) { this.canExport = canExport; }
        public DataScope getDataScope() { return dataScope; }
        public void setDataScope(DataScope dataScope) { this.dataScope = dataScope; }
    }

    public static class RolePermissionsForm {
        @NotBlank(message = "Role name is required.")
        @Size(max = 80)
        private String roleName;

        @Size(max = 250)
        private String description;

        private List<RolePermissionRow> rows = new ArrayList<>();

        public String getRoleName() { return roleName; }
        public void setRoleName(String roleName) { this.roleName = roleName; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public List<RolePermissionRow> getRows() { return rows; }
        public void setRows(List<RolePermissionRow> rows) { this.rows = rows; }
    }
}
