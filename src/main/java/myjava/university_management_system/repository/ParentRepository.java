package myjava.university_management_system.repository;

import java.util.List;
import java.util.Optional;
import myjava.university_management_system.model.people.Parent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ParentRepository extends JpaRepository<Parent, Long> {

    boolean existsByParentCodeIgnoreCase(String parentCode);

    Optional<Parent> findByParentCodeIgnoreCase(String parentCode);

    @Query("SELECT p.parentCode FROM Parent p")
    List<String> findAllParentCodes();

    @Query("""
        SELECT p FROM Parent p
        WHERE (:q IS NULL OR :q = ''
               OR LOWER(p.parentCode) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(p.fullName) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(COALESCE(p.phone, '')) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(COALESCE(p.email, '')) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(COALESCE(p.occupation, '')) LIKE LOWER(CONCAT('%', :q, '%')))
        """)
    Page<Parent> search(@Param("q") String q, Pageable pageable);
}
