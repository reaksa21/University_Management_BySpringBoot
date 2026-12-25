package myjava.university_management_system.repository;

import java.util.List;
import myjava.university_management_system.model.auth.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
    List<Permission> findAllByOrderBySortOrderAscModuleNameAsc();
}
