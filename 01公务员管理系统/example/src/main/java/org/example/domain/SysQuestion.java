package org.example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * @Classname SysQuestion
 * @Description 题目 实体类
 */
@Entity
@Data
public class SysQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;

    @Column(nullable =  true )
    private String questionTitle;

    @Column(nullable =  true )
    private String optionA;

    @Column(nullable =  true )
    private String optionB;

    @Column(nullable =  true )
    private String optionC;

    @Column(nullable =  true )
    private String optionD;

    @Column(nullable =  true )
    private String rightKey;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "knowledgePoints")
    private SysKnowledge knowledgePoints;

    @Column(nullable =  true )
    private String questionType;

    @Column(nullable =  true )
    private Long questionHardLevel;

    @Column(nullable =  true )
    private String shortAnswerArticle;

    @Column(nullable =  true )
    private String shortAnswerQuestion;
}
