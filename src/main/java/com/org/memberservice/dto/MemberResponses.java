package com.org.memberservice.dto;

import com.org.memberservice.domain.*;
import java.time.LocalDateTime;
import java.util.List;

public final class MemberResponses {
    private MemberResponses() { }

    public record Grade(Long id, String name, Integer level, String description) {
        public static Grade from(MemberGrade grade) {
            return new Grade(grade.getId(), grade.getName(), grade.getLevel(), grade.getDescription());
        }
    }

    public record MenuPermission(Long menuId, String code, String name, String path, boolean granted) {
        public static MenuPermission from(Menu menu, boolean granted) {
            return new MenuPermission(menu.getId(), menu.getCode(), menu.getName(), menu.getPath(), granted);
        }
    }

    public record Detail(Long id, String email, String name, String phone, Grade grade,
                         MemberStatus status, LocalDateTime createdAt, LocalDateTime updatedAt,
                         LocalDateTime withdrawnAt) {
        public static Detail from(Member member) {
            return new Detail(member.getId(), member.getEmail(), member.getName(), member.getPhone(),
                    Grade.from(member.getGrade()), member.getStatus(), member.getCreatedAt(),
                    member.getUpdatedAt(), member.getWithdrawnAt());
        }
    }

    public record PermissionDetail(Detail member, List<MenuPermission> menus) { }
}
