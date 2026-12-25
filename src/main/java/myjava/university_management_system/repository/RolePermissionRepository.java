package myjava.university_management_system.repository;

import java.util.List;
import java.util.Optional;
import myjava.university_management_system.model.auth.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RolePermissionRepository extends JpaRepository<RolePermission, Long> {

    @Query("""
           SELECT rp FROM RolePermission rp
           JOIN FETCH rp.permission
           WHERE rp.role.roleId = :roleId
           """)
    List<RolePermission> findAllByRoleIdWithPermission(@Param("roleId") Long roleId);

    Optional<RolePermission> findByRole_RoleIdAndPermission_PermissionId(Long roleId, Long permissionId);
    void deleteByRole_RoleId(Long roleId);
}
