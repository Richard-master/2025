package org.example.service;

import org.example.domain.SysExam;
import org.example.domain.Menu;
import org.example.domain.SysQuestion;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.MenuRepository;
import org.example.repository.SysExamRepository;
import org.example.repository.SysQuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Classname SysExamService
 * @Description 试卷服务层
 */
@Service
public class SysExamService {

    @Autowired
    private SysExamRepository sysExamRepository;

    @Autowired
    private SysQuestionRepository sysQuestionRepository;

    @Autowired
    private MenuRepository menuRepository;

    public List<SysExam> findAllSysExams(Map<String, Object> params) {
        Specification<SysExam> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (params.get("sysExamName") != null && !params.get("sysExamName").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("sysExamName"), "%" + params.get("sysExamName") + "%"));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return sysExamRepository.findAll(specification);
    }

    public SysExam createSysExam(SysExam sysExam) {
        return sysExamRepository.save(sysExam);
    }

    public SysExam updateSysExam(SysExam sysExam) {
        return sysExamRepository.save(sysExam);
    }

    public void deleteSysExam(Long id) {
            sysExamRepository.deleteById(id);
    }

    /**
     * 组卷
     */
    public void composeExam(Long id) {
        System.out.println(id);

        // 根据 ID 查找试卷
        SysExam exam = sysExamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("试卷不存在"));

        Long questionCount = exam.getQuestionCount();
        Long examDifficultyLevel = exam.getExamHardLevel();

        // 获取所有题目列表
        List<SysQuestion> collect = sysQuestionRepository.findAll();

        List<SysQuestion> allQuestions = null;
        if (exam.getExamType().equals("申论")){
            allQuestions = collect.stream().filter(item -> item.getShortAnswerArticle() != null).collect(Collectors.toList());
        }else{
            allQuestions = collect.stream().filter(item -> item.getShortAnswerArticle() == null).collect(Collectors.toList());
        }



        // 根据难度值对题目进行分组
        List<List<SysQuestion>> groupedQuestions = new ArrayList<>();
        for (int i = 1; i < 5; i++) { // 假设难度分为 10 个等级
            groupedQuestions.add(new ArrayList<>());
        }
        for (SysQuestion question : allQuestions) {
            Long difficultyLevel = question.getQuestionHardLevel();
            groupedQuestions.get(Math.toIntExact(difficultyLevel)).add(question);
        }

        System.out.println("groupedQuestions--------"+groupedQuestions);

        Set<SysQuestion> selectedQuestions = new HashSet<>();
        double targetAverageDifficulty = examDifficultyLevel.doubleValue() / questionCount;
        double currentAverageDifficulty = 0;

        for (int i = 0; i < questionCount; i++) {
            selectedQuestions.add(allQuestions.get(i));
        }

        System.out.println("selectedQuestions====="+selectedQuestions);

        exam.setQuestions(selectedQuestions);
        System.out.println(exam);
        sysExamRepository.save(exam);
    }

    public SysExam findById(Long id) {
        return sysExamRepository.findById(id).get();
    }
}
