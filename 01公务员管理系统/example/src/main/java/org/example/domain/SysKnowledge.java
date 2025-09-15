package org.example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * @Classname SysKnowledge
 * @Description 知识点 实体类
 */
@Entity
@Data
public class SysKnowledge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long knowledgePointId;
    @Column(nullable =  true )
    private String knowledgeName;
    @Column(nullable =  true )
    private String knowledgeHardLevel;
}
