package myjava.university_management_system.service;

import java.util.List;
import myjava.university_management_system.dto.user.RoleDtos.RoleForm;
import myjava.university_management_system.dto.user.RoleDtos.RolePermissionsForm;
import myjava.university_management_system.dto.user.RoleDtos.RoleRow;
import myjava.university_management_system.dto.user.UserDtos.PasswordResetForm;
import myjava.university_management_system.dto.user.UserDtos.UserCreateForm;
import myjava.university_management_system.dto.user.UserDtos.UserEditForm;
import myjava.university_management_system.dto.user.UserDtos.UserRow;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserRbacService {
    Page<UserRow> searchUsers(String q, Long roleId, Pageable pageable);
    UserRow findUser(Long userId);
    UserEditForm getUserEditForm(Long userId);
    Long createUser(UserCreateForm form);
    void updateUser(Long userId, UserEditForm form, Long actingUserId);
    void resetPassword(Long userId, PasswordResetForm form);
    boolean toggleUserStatus(Long userId, Long actingUserId);

    List<RoleRow> findAllRoles();
    RoleRow findRole(Long roleId);
    Long createRole(RoleForm form);
    void deleteRole(Long roleId);
    RolePermissionsForm getRolePermissionsForm(Long roleId);
    void saveRolePermissions(Long roleId, RolePermissionsForm form);
}
