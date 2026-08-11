package com.org.memberservice.domain;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "member_permissions")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class MemberPermission {
    @EmbeddedId
    private Id id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("memberId")
    @JoinColumn(name = "member_id")
    private Member member;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("menuId")
    @JoinColumn(name = "menu_id")
    private Menu menu;

    @Embeddable
    @Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
    public static class Id implements Serializable {
        private Long memberId;
        private Long menuId;
    }
}
