package myjava.university_management_system.model.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import myjava.university_management_system.enums.DataScope;

@Entity
@Table(name = "role_permissions", schema = "dbo")
public class RolePermission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_permission_id")
    private Long rolePermissionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "permission_id", nullable = false)
    private Permission permission;

    @Column(name = "can_view", nullable = false)
    private boolean canView;

    @Column(name = "can_create", nullable = false)
    private boolean canCreate;

    @Column(name = "can_edit", nullable = false)
    private boolean canEdit;

    @Column(name = "can_delete", nullable = false)
    private boolean canDelete;

    @Column(name = "can_approve", nullable = false)
    private boolean canApprove;

    @Column(name = "can_export", nullable = false)
    private boolean canExport;

    @Enumerated(EnumType.STRING)
    @Column(name = "data_scope", nullable = false, length = 20)
    private DataScope dataScope = DataScope.NONE;

    protected RolePermission() {
    }

    public RolePermission(Role role, Permission permission) {
        this.role = role;
        this.permission = permission;
        this.dataScope = DataScope.NONE;
    }

    public void updatePermissions(boolean canView, boolean canCreate, boolean canEdit,
                                  boolean canDelete, boolean canApprove, boolean canExport,
                                  DataScope dataScope) {
        this.canView = canView;
        this.canCreate = canCreate;
        this.canEdit = canEdit;
        this.canDelete = canDelete;
        this.canApprove = canApprove;
        this.canExport = canExport;
        this.dataScope = dataScope != null ? dataScope : DataScope.NONE;
    }

    public boolean hasAnyPermission() {
        return canView || canCreate || canEdit || canDelete || canApprove || canExport;
    }

    public List<String> toAuthorityCodes() {
        List<String> list = new ArrayList<>();
        String module = permission.getModuleCode();
        if (canView)    list.add(module + "_VIEW");
        if (canCreate)  list.add(module + "_CREATE");
        if (canEdit)    list.add(module + "_EDIT");
        if (canDelete)  list.add(module + "_DELETE");
        if (canApprove) list.add(module + "_APPROVE");
        if (canExport)  list.add(module + "_EXPORT");
        return list;
    }

    public Long getRolePermissionId() { return rolePermissionId; }
    public Role getRole() { return role; }
    public Permission getPermission() { return permission; }
    public boolean isCanView() { return canView; }
    public boolean isCanCreate() { return canCreate; }
    public boolean isCanEdit() { return canEdit; }
    public boolean isCanDelete() { return canDelete; }
    public boolean isCanApprove() { return canApprove; }
    public boolean isCanExport() { return canExport; }
    public DataScope getDataScope() { return dataScope; }
}
