package org.example.service;

import org.example.domain.SysKnowledge;
import org.example.domain.Menu;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.MenuRepository;
import org.example.repository.SysKnowledgeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.*;

/**
 * @Classname SysKnowledgeService
 * @Description 知识点服务层
 */
@Service
public class SysKnowledgeService {

    @Autowired
    private SysKnowledgeRepository sysKnowledgeRepository;

    @Autowired
    private MenuRepository menuRepository;

    public List<SysKnowledge> findAllSysKnowledges(Map<String, Object> params) {
        Specification<SysKnowledge> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (params.get("sysKnowledgeName") != null && !params.get("sysKnowledgeName").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("sysKnowledgeName"), "%" + params.get("sysKnowledgeName") + "%"));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return sysKnowledgeRepository.findAll(specification);
    }

    public SysKnowledge createSysKnowledge(SysKnowledge sysKnowledge) {
        return sysKnowledgeRepository.save(sysKnowledge);
    }

    public SysKnowledge updateSysKnowledge(SysKnowledge sysKnowledge) {
        return sysKnowledgeRepository.save(sysKnowledge);
    }

    public void deleteSysKnowledge(Long id) {
            sysKnowledgeRepository.deleteById(id);
    }
}
