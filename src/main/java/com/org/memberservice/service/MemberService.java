package com.org.memberservice.service;

import com.org.memberservice.domain.*;
import com.org.memberservice.dto.MemberRequests;
import com.org.memberservice.dto.MemberResponses;
import com.org.memberservice.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {
    private final MemberRepository memberRepository;
    private final MemberGradeRepository gradeRepository;
    private final MenuRepository menuRepository;
    private final MemberPermissionRepository permissionRepository;

    @Transactional
    public MemberResponses.Detail create(MemberRequests.Create request) {
        if (memberRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("이미 등록된 이메일입니다.");
        }
        Member member = Member.builder()
                .email(request.email()).name(request.name()).phone(request.phone())
                .grade(findGrade(request.gradeId())).status(MemberStatus.ACTIVE).build();
        return MemberResponses.Detail.from(memberRepository.save(member));
    }

    @Transactional
    public MemberResponses.Detail update(Long id, MemberRequests.Update request) {
        Member member = findMember(id);
        if (!member.getEmail().equals(request.email()) && memberRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("이미 등록된 이메일입니다.");
        }
        member.setEmail(request.email());
        member.setName(request.name());
        member.setPhone(request.phone());
        member.setGrade(findGrade(request.gradeId()));
        return MemberResponses.Detail.from(member);
    }

    public List<MemberResponses.Detail> list(boolean includeWithdrawn) {
        List<Member> members = includeWithdrawn
                ? memberRepository.findAll()
                : memberRepository.findAllByStatusOrderByCreatedAtDesc(MemberStatus.ACTIVE);
        return members.stream().map(MemberResponses.Detail::from).toList();
    }

    public MemberResponses.Detail detail(Long id) {
        return MemberResponses.Detail.from(findMember(id));
    }

    public MemberResponses.Detail detailByEmail(String email) {
        return MemberResponses.Detail.from(findMemberByEmail(email));
    }

    public MemberResponses.Grade grade(Long id) {
        return MemberResponses.Grade.from(findMember(id).getGrade());
    }

    @Transactional
    public MemberResponses.Detail updateGrade(String email, Long gradeId) {
        Member member = findMemberByEmail(email);
        member.setGrade(findGrade(gradeId));
        return MemberResponses.Detail.from(member);
    }

    public MemberResponses.PermissionDetail permissions(Long id) {
        Member member = findMember(id);
        List<MemberPermission> granted = permissionRepository.findAllByMemberIdOrderByMenuSortOrder(id);
        var grantedIds = granted.stream().map(permission -> permission.getMenu().getId()).collect(java.util.stream.Collectors.toSet());
        List<MemberResponses.MenuPermission> menus = menuRepository.findAll().stream()
                .filter(Menu::isEnabled)
                .sorted(java.util.Comparator.comparing(Menu::getSortOrder))
                .map(menu -> MemberResponses.MenuPermission.from(menu, grantedIds.contains(menu.getId())))
                .toList();
        return new MemberResponses.PermissionDetail(MemberResponses.Detail.from(member), menus);
    }

    @Transactional
    public void grantPermission(Long memberId, Long menuId) {
        Member member = findMember(memberId);
        Menu menu = menuRepository.findById(menuId).orElseThrow(() -> new IllegalArgumentException("메뉴를 찾을 수 없습니다."));
        if (!permissionRepository.existsByMemberIdAndMenuId(memberId, menuId)) {
            permissionRepository.save(MemberPermission.builder()
                    .id(new MemberPermission.Id(memberId, menuId)).member(member).menu(menu).build());
        }
    }

    @Transactional
    public void revokePermission(Long memberId, Long menuId) {
        permissionRepository.deleteById(new MemberPermission.Id(memberId, menuId));
    }

    @Transactional
    public void withdraw(Long id) {
        Member member = findMember(id);
        member.setStatus(MemberStatus.WITHDRAWN);
        member.setWithdrawnAt(LocalDateTime.now());
    }

    private Member findMember(Long id) {
        return memberRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));
    }

    private Member findMemberByEmail(String email) {
        return memberRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));
    }

    private MemberGrade findGrade(Long id) {
        return gradeRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("등급을 찾을 수 없습니다."));
    }
}
