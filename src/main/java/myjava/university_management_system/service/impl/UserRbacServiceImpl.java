package myjava.university_management_system.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import myjava.university_management_system.dto.user.RoleDtos.RoleForm;
import myjava.university_management_system.dto.user.RoleDtos.RolePermissionRow;
import myjava.university_management_system.dto.user.RoleDtos.RolePermissionsForm;
import myjava.university_management_system.dto.user.RoleDtos.RoleRow;
import myjava.university_management_system.dto.user.UserDtos.PasswordResetForm;
import myjava.university_management_system.dto.user.UserDtos.UserCreateForm;
import myjava.university_management_system.dto.user.UserDtos.UserEditForm;
import myjava.university_management_system.dto.user.UserDtos.UserRow;
import myjava.university_management_system.enums.DataScope;
import myjava.university_management_system.model.auth.Permission;
import myjava.university_management_system.model.auth.Role;
import myjava.university_management_system.model.auth.RolePermission;
import myjava.university_management_system.model.auth.User;
import myjava.university_management_system.repository.PermissionRepository;
import myjava.university_management_system.repository.RolePermissionRepository;
import myjava.university_management_system.repository.RoleRepository;
import myjava.university_management_system.repository.UserRepository;
import myjava.university_management_system.service.UserRbacService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserRbacServiceImpl implements UserRbacService {

    private static final String ADMIN_CODE = "ADMIN";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RolePermissionRepository rolePermissionRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRbacServiceImpl(UserRepository userRepository,
                               RoleRepository roleRepository,
                               PermissionRepository permissionRepository,
                               RolePermissionRepository rolePermissionRepository,
                               PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.rolePermissionRepository = rolePermissionRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserRow> searchUsers(String q, Long roleId, Pageable pageable) {
        String term = q == null ? "" : q.trim();
        return userRepository.search(term, roleId, pageable).map(this::toUserRow);
    }

    @Override
    @Transactional(readOnly = true)
    public UserRow findUser(Long userId) {
        User u = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
        return toUserRow(u);
    }

    @Override
    @Transactional(readOnly = true)
    public UserEditForm getUserEditForm(Long userId) {
        User u = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
        UserEditForm f = new UserEditForm();
        f.setUsername(u.getUsername());
        f.setFullName(u.getFullName());
        f.setEmail(u.getEmail());
        f.setRoleId(u.getRole().getRoleId());
        f.setActive(u.isActive());
        return f;
    }

    @Override
    @Transactional
    public Long createUser(UserCreateForm form) {
        String username = form.getUsername().trim().toLowerCase();
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new IllegalArgumentException("Username '" + username + "' already exists.");
        }
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and confirm password do not match.");
        }
        Role role = roleRepository.findById(form.getRoleId())
                .orElseThrow(() -> new IllegalArgumentException("Selected role not found."));

        User user = new User(
                username,
                blankToNull(form.getEmail()),
                passwordEncoder.encode(form.getPassword()),
                role,
                form.getFullName().trim()
        );
        user.changeActiveStatus(form.isActive());
        user.resetPassword(user.getPasswordHash(), form.isMustChangePassword());
        return userRepository.save(user).getUserId();
    }

    @Override
    @Transactional
    public void updateUser(Long userId, UserEditForm form, Long actingUserId) {
        User user = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
        Role newRole = roleRepository.findById(form.getRoleId())
                .orElseThrow(() -> new IllegalArgumentException("Selected role not found."));

        boolean wasActiveAdmin = ADMIN_CODE.equalsIgnoreCase(user.getRole().getRoleCode()) && user.isActive();
        boolean willBeActiveAdmin = ADMIN_CODE.equalsIgnoreCase(newRole.getRoleCode()) && form.isActive();

        if (userId.equals(actingUserId)) {
            if (!form.isActive()) {
                throw new IllegalArgumentException("You cannot deactivate your own account.");
            }
            if (!ADMIN_CODE.equalsIgnoreCase(newRole.getRoleCode())) {
                throw new IllegalArgumentException("You cannot remove the ADMIN role from your own account.");
            }
        }
        if (wasActiveAdmin && !willBeActiveAdmin
                && userRepository.countByRole_RoleCodeIgnoreCaseAndActiveTrue(ADMIN_CODE) <= 1) {
            throw new IllegalArgumentException("At least one active ADMIN account must remain.");
        }

        user.setFullName(form.getFullName().trim());
        user.setEmail(blankToNull(form.getEmail()));
        user.setRole(newRole);
        user.changeActiveStatus(form.isActive());
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void resetPassword(Long userId, PasswordResetForm form) {
        if (!form.getNewPassword().equals(form.getConfirmPassword())) {
            throw new IllegalArgumentException("New password and confirm password do not match.");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
        user.resetPassword(passwordEncoder.encode(form.getNewPassword()), form.isMustChangePassword());
        userRepository.save(user);
    }

    @Override
    @Transactional
    public boolean toggleUserStatus(Long userId, Long actingUserId) {
        if (userId.equals(actingUserId)) {
            throw new IllegalArgumentException("You cannot deactivate your own account.");
        }
        User user = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
        boolean target = !user.isActive();
        if (!target && ADMIN_CODE.equalsIgnoreCase(user.getRole().getRoleCode())
                && userRepository.countByRole_RoleCodeIgnoreCaseAndActiveTrue(ADMIN_CODE) <= 1) {
            throw new IllegalArgumentException("At least one active ADMIN account must remain.");
        }
        user.changeActiveStatus(target);
        userRepository.save(user);
        return target;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleRow> findAllRoles() {
        return roleRepository.findAllByOrderBySystemRoleDescRoleNameAsc().stream()
                .map(this::toRoleRow)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoleRow findRole(Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role not found."));
        return toRoleRow(role);
    }

    @Override
    @Transactional
    public Long createRole(RoleForm form) {
        String code = form.getRoleCode().trim().toUpperCase();
        if (code.startsWith("ROLE_")) {
            throw new IllegalArgumentException("Do not include the 'ROLE_' prefix in role code.");
        }
        if (roleRepository.existsByRoleCodeIgnoreCase(code)) {
            throw new IllegalArgumentException("Role code '" + code + "' already exists.");
        }
        Role saved = roleRepository.save(new Role(
                code,
                form.getRoleName().trim(),
                blankToNull(form.getDescription()),
                false
        ));
        for (Permission p : permissionRepository.findAllByOrderBySortOrderAscModuleNameAsc()) {
            rolePermissionRepository.save(new RolePermission(saved, p));
        }
        return saved.getRoleId();
    }

    @Override
    @Transactional
    public void deleteRole(Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role not found."));
        if (role.isSystemRole()) {
            throw new IllegalArgumentException("System roles cannot be deleted.");
        }
        long assigned = userRepository.countByRole_RoleId(roleId);
        if (assigned > 0) {
            throw new IllegalArgumentException("Cannot delete role while " + assigned + " user(s) are assigned to it.");
        }
        rolePermissionRepository.deleteByRole_RoleId(roleId);
        roleRepository.delete(role);
    }

    @Override
    @Transactional(readOnly = true)
    public RolePermissionsForm getRolePermissionsForm(Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role not found."));

        Map<Long, RolePermission> existing = new HashMap<>();
        for (RolePermission rp : rolePermissionRepository.findAllByRoleIdWithPermission(roleId)) {
            existing.put(rp.getPermission().getPermissionId(), rp);
        }

        List<RolePermissionRow> rows = new ArrayList<>();
        for (Permission p : permissionRepository.findAllByOrderBySortOrderAscModuleNameAsc()) {
            RolePermissionRow row = new RolePermissionRow();
            row.setPermissionId(p.getPermissionId());
            row.setModuleCode(p.getModuleCode());
            row.setModuleName(p.getModuleName());
            RolePermission rp = existing.get(p.getPermissionId());
            if (rp != null) {
                row.setCanView(rp.isCanView());
                row.setCanCreate(rp.isCanCreate());
                row.setCanEdit(rp.isCanEdit());
                row.setCanDelete(rp.isCanDelete());
                row.setCanApprove(rp.isCanApprove());
                row.setCanExport(rp.isCanExport());
                row.setDataScope(rp.getDataScope());
            } else {
                row.setDataScope(DataScope.NONE);
            }
            rows.add(row);
        }

        RolePermissionsForm form = new RolePermissionsForm();
        form.setRoleName(role.getRoleName());
        form.setDescription(role.getDescription());
        form.setRows(rows);
        return form;
    }

    @Override
    @Transactional
    public void saveRolePermissions(Long roleId, RolePermissionsForm form) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role not found."));
        role.setRoleName(form.getRoleName().trim());
        role.setDescription(blankToNull(form.getDescription()));
        roleRepository.save(role);

        Map<Long, Permission> permMap = new HashMap<>();
        for (Permission p : permissionRepository.findAll()) {
            permMap.put(p.getPermissionId(), p);
        }

        if (form.getRows() == null) {
            return;
        }
        for (RolePermissionRow row : form.getRows()) {
            if (row.getPermissionId() == null) continue;
            Permission perm = permMap.get(row.getPermissionId());
            if (perm == null) continue;

            RolePermission rp = rolePermissionRepository
                    .findByRole_RoleIdAndPermission_PermissionId(roleId, perm.getPermissionId())
                    .orElseGet(() -> new RolePermission(role, perm));
            rp.updatePermissions(
                    row.isCanView(), row.isCanCreate(), row.isCanEdit(),
                    row.isCanDelete(), row.isCanApprove(), row.isCanExport(),
                    row.getDataScope()
            );
            rolePermissionRepository.save(rp);
        }
    }

    private UserRow toUserRow(User u) {
        return new UserRow(
                u.getUserId(), u.getUsername(), u.getFullName(), u.getEmail(),
                u.getRole().getRoleId(), u.getRole().getRoleCode(), u.getRole().getRoleName(),
                u.isActive(), u.isMustChangePassword(), u.getLastLoginAt()
        );
    }

    private RoleRow toRoleRow(Role r) {
        long userCount = userRepository.countByRole_RoleId(r.getRoleId());
        long activeModules = rolePermissionRepository.findAllByRoleIdWithPermission(r.getRoleId()).stream()
                .filter(RolePermission::hasAnyPermission)
                .count();
        return new RoleRow(
                r.getRoleId(), r.getRoleCode(), r.getRoleName(),
                r.getDescription(), r.isSystemRole(), userCount, activeModules
        );
    }

    private String blankToNull(String value) {
        if (value == null || value.isBlank()) return null;
        return value.trim();
    }
}
