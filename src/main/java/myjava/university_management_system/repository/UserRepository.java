package myjava.university_management_system.repository;

import java.util.Optional;
import myjava.university_management_system.model.auth.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("""
           SELECT u FROM User u
           JOIN FETCH u.role
           WHERE LOWER(u.username) = LOWER(:username)
           """)
    Optional<User> findByUsernameWithRole(@Param("username") String username);

    @Query("""
           SELECT u FROM User u
           JOIN FETCH u.role
           WHERE u.userId = :id
           """)
    Optional<User> findByIdWithRole(@Param("id") Long id);

    @Query(
        value = """
                SELECT u FROM User u
                JOIN FETCH u.role r
                WHERE (:roleId IS NULL OR r.roleId = :roleId)
                  AND (:q = ''
                       OR LOWER(u.username) LIKE LOWER(CONCAT('%', :q, '%'))
                       OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :q, '%'))
                       OR LOWER(COALESCE(u.email, '')) LIKE LOWER(CONCAT('%', :q, '%')))
                """,
        countQuery = """
                SELECT COUNT(u) FROM User u
                WHERE (:roleId IS NULL OR u.role.roleId = :roleId)
                  AND (:q = ''
                       OR LOWER(u.username) LIKE LOWER(CONCAT('%', :q, '%'))
                       OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :q, '%'))
                       OR LOWER(COALESCE(u.email, '')) LIKE LOWER(CONCAT('%', :q, '%')))
                """
    )
    Page<User> search(@Param("q") String q, @Param("roleId") Long roleId, Pageable pageable);

    boolean existsByUsernameIgnoreCase(String username);
    long countByRole_RoleId(Long roleId);
    long countByRole_RoleCodeIgnoreCaseAndActiveTrue(String roleCode);
}
