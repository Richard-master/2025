package org.example.repository;

import org.example.domain.SysKnowledge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * @Classname SysKnowledgeRepository
 * @Description 知识点仓库，DAO层
 */
public interface SysKnowledgeRepository extends JpaRepository<SysKnowledge, Long>, JpaSpecificationExecutor<SysKnowledge> {
}
