package com.org.memberservice.dto;

import jakarta.validation.constraints.*;

public final class MemberRequests {
    private MemberRequests() { }

    public record Create(
            @NotBlank @Email String email,
            @NotBlank String name,
            String phone,
            @NotNull Long gradeId
    ) { }

    public record Update(
            @NotBlank @Email String email,
            @NotBlank String name,
            String phone,
            @NotNull Long gradeId
    ) { }

    public record GradeUpdate(@NotNull Long gradeId) { }
}
