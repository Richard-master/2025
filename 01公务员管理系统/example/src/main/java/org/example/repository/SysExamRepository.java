package org.example.repository;

import org.example.domain.SysExam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * @Classname SysExamRepository
 * @Description 试卷仓库，DAO层
 */
public interface SysExamRepository extends JpaRepository<SysExam, Long>, JpaSpecificationExecutor<SysExam> {
}
