package org.example.service;

import org.example.domain.SysQuestion;
import org.example.domain.Menu;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.MenuRepository;
import org.example.repository.SysQuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.*;

/**
 * @Classname SysQuestionService
 * @Description 题目服务层
 */
@Service
public class SysQuestionService {

    @Autowired
    private SysQuestionRepository sysQuestionRepository;

    @Autowired
    private MenuRepository menuRepository;

    public List<SysQuestion> findAllSysQuestions(Map<String, Object> params) {
        Specification<SysQuestion> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (params.get("sysQuestionName") != null && !params.get("sysQuestionName").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("sysQuestionName"), "%" + params.get("sysQuestionName") + "%"));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return sysQuestionRepository.findAll(specification);
    }

    public SysQuestion createSysQuestion(SysQuestion sysQuestion) {
        return sysQuestionRepository.save(sysQuestion);
    }

    public SysQuestion updateSysQuestion(SysQuestion sysQuestion) {
        return sysQuestionRepository.save(sysQuestion);
    }

    public void deleteSysQuestion(Long id) {
            sysQuestionRepository.deleteById(id);
    }
}
