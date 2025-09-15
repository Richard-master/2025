package org.example.domain;

import lombok.Data;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * @Classname SysExam
 * @Description 试卷 实体类
 */
@Entity
@Data
public class SysExam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long examId;
    @Column(nullable =  true )
    private String examName;
    @Column(nullable =  true )
    private Long examHardLevel;
    @Column(nullable =  true )
    private Long questionCount;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "exam_question",
            joinColumns = @JoinColumn(name = "exam_id"),
            inverseJoinColumns = @JoinColumn(name = "question_id")
    )
    private Set<SysQuestion> questions = new HashSet<>();

    @Column(nullable =  true )
    private String examType;
}
