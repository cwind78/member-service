package com.org.memberservice.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "member_grades")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class MemberGrade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private String name;
    @Column(nullable = false)
    private Integer level;
    private String description;
}
