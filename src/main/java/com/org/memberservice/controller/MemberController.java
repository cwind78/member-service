package com.org.memberservice.controller;

import com.org.memberservice.dto.MemberRequests;
import com.org.memberservice.dto.MemberResponses;
import com.org.memberservice.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponses.Detail create(@Valid @RequestBody MemberRequests.Create request) {
        return memberService.create(request);
    }

    @PutMapping("/{id}")
    public MemberResponses.Detail update(@PathVariable Long id, @Valid @RequestBody MemberRequests.Update request) {
        return memberService.update(id, request);
    }

    @GetMapping
    public List<MemberResponses.Detail> list(@RequestParam(defaultValue = "false") boolean includeWithdrawn) {
        return memberService.list(includeWithdrawn);
    }

    @GetMapping("/by-email")
    public MemberResponses.Detail detail(@RequestParam String email) { return memberService.detailByEmail(email); }

    @GetMapping("/{id}/grade")
    public MemberResponses.Grade grade(@PathVariable Long id) { return memberService.grade(id); }

    @PutMapping("/by-email/grade")
    public MemberResponses.Detail updateGrade(@RequestParam String email,
                                               @Valid @RequestBody MemberRequests.GradeUpdate request) {
        return memberService.updateGrade(email, request.gradeId());
    }

    @GetMapping("/{id}/permissions")
    public MemberResponses.PermissionDetail permissions(@PathVariable Long id) { return memberService.permissions(id); }

    @PutMapping("/{id}/permissions/{menuId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void grantPermission(@PathVariable Long id, @PathVariable Long menuId) {
        memberService.grantPermission(id, menuId);
    }

    @DeleteMapping("/{id}/permissions/{menuId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void revokePermission(@PathVariable Long id, @PathVariable Long menuId) {
        memberService.revokePermission(id, menuId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void withdraw(@PathVariable Long id) { memberService.withdraw(id); }
}
