package com.org.memberservice.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "menus")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Menu {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 100)
    private String code;
    @Column(nullable = false, length = 100)
    private String name;
    private String path;
    private Long parentId;
    @Column(nullable = false)
    private Integer sortOrder;
    @Column(nullable = false)
    private boolean enabled;
}
