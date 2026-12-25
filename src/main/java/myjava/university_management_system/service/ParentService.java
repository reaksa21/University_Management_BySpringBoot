package myjava.university_management_system.service;

import myjava.university_management_system.dto.parent.ParentFormDto;
import myjava.university_management_system.dto.parent.ParentListDto;
import org.springframework.data.domain.Page;

public interface ParentService {
    Page<ParentListDto> search(String q, int page, int size);
    ParentFormDto getFormById(Long parentId);
    Long create(ParentFormDto form);
    void update(Long parentId, ParentFormDto form);
    void toggleStatus(Long parentId);
    String previewNextCode();
}
