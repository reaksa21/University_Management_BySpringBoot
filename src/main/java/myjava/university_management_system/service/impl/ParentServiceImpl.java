package myjava.university_management_system.service.impl;

import java.util.List;
import myjava.university_management_system.dto.parent.ParentFormDto;
import myjava.university_management_system.dto.parent.ParentListDto;
import myjava.university_management_system.model.people.Parent;
import myjava.university_management_system.repository.ParentRepository;
import myjava.university_management_system.service.ParentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ParentServiceImpl implements ParentService {

    private final ParentRepository parentRepository;

    public ParentServiceImpl(ParentRepository parentRepository) {
        this.parentRepository = parentRepository;
    }

    @Override
    public Page<ParentListDto> search(String q, int page, int size) {
        String term = (q == null) ? "" : q.trim();
        PageRequest pageable = PageRequest.of(Math.max(page, 0), size, Sort.by(Sort.Direction.DESC, "parentId"));
        return parentRepository.search(term, pageable).map(ParentListDto::fromEntity);
    }

    @Override
    public ParentFormDto getFormById(Long parentId) {
        Parent parent = parentRepository.findById(parentId)
                .orElseThrow(() -> new IllegalArgumentException("Parent not found: " + parentId));
        return ParentFormDto.fromEntity(parent);
    }

    @Override
    public String previewNextCode() {
        return generateNextCode("PAR-", parentRepository.findAllParentCodes());
    }

    @Override
    @Transactional
    public Long create(ParentFormDto form) {
        String code = generateNextCode("PAR-", parentRepository.findAllParentCodes());
        while (parentRepository.existsByParentCodeIgnoreCase(code)) {
            int next = Integer.parseInt(code.substring(4)) + 1;
            code = String.format("PAR-%03d", next);
        }

        Parent parent = new Parent(
                code,
                requireText(form.getFullName(), "Full name is required."),
                form.getGender(),
                trimToNull(form.getPhone()),
                trimToNull(form.getOccupation())
        );
        parent.setEmail(trimToNull(form.getEmail()));
        parent.setAddress(trimToNull(form.getAddress()));
        parent.setStatus(normalizeStatus(form.getStatus()));

        return parentRepository.save(parent).getParentId();
    }

    @Override
    @Transactional
    public void update(Long parentId, ParentFormDto form) {
        Parent parent = parentRepository.findById(parentId)
                .orElseThrow(() -> new IllegalArgumentException("Parent not found: " + parentId));

        parent.setFullName(requireText(form.getFullName(), "Full name is required."));
        parent.setGender(form.getGender());
        parent.setPhone(trimToNull(form.getPhone()));
        parent.setEmail(trimToNull(form.getEmail()));
        parent.setOccupation(trimToNull(form.getOccupation()));
        parent.setAddress(trimToNull(form.getAddress()));
        parent.setStatus(normalizeStatus(form.getStatus()));

        parentRepository.save(parent);
    }

    @Override
    @Transactional
    public void toggleStatus(Long parentId) {
        Parent parent = parentRepository.findById(parentId)
                .orElseThrow(() -> new IllegalArgumentException("Parent not found: " + parentId));
        String next = "ACTIVE".equalsIgnoreCase(parent.getStatus()) ? "INACTIVE" : "ACTIVE";
        parent.setStatus(next);
        parentRepository.save(parent);
    }

    private String generateNextCode(String prefix, List<String> existingCodes) {
        int max = 0;
        for (String code : existingCodes) {
            if (code != null && code.toUpperCase().startsWith(prefix)) {
                try {
                    int n = Integer.parseInt(code.substring(prefix.length()));
                    if (n > max) {
                        max = n;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("%s%03d", prefix, max + 1);
    }

    private String normalizeStatus(String status) {
        return "INACTIVE".equalsIgnoreCase(status) ? "INACTIVE" : "ACTIVE";
    }

    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    private String trimToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
