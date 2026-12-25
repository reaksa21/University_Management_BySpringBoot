package myjava.university_management_system.repository;

import java.util.List;
import java.util.Optional;
import myjava.university_management_system.model.auth.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleCode(String roleCode);
    boolean existsByRoleCodeIgnoreCase(String roleCode);
    List<Role> findAllByOrderBySystemRoleDescRoleNameAsc();
}
