package org.example.repository;

import org.example.domain.SysQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * @Classname SysQuestionRepository
 * @Description 题目仓库，DAO层
 */
public interface SysQuestionRepository extends JpaRepository<SysQuestion, Long>, JpaSpecificationExecutor<SysQuestion> {
}
