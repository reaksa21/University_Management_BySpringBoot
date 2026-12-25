package myjava.university_management_system.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CrudService<ID, REQ, RES> {
    Page<RES> findAll(Pageable pageable);
    RES findById(ID id);
    RES create(REQ request);
    RES update(ID id, REQ request);
    void deactivate(ID id);
}
