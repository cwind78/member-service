package com.org.memberservice.repository;

import com.org.memberservice.domain.MemberPermission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MemberPermissionRepository extends JpaRepository<MemberPermission, MemberPermission.Id> {
    List<MemberPermission> findAllByMemberIdOrderByMenuSortOrder(Long memberId);
    boolean existsByMemberIdAndMenuId(Long memberId, Long menuId);
}
