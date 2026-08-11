package com.org.memberservice.repository;

import com.org.memberservice.domain.Member;
import com.org.memberservice.domain.MemberStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    boolean existsByEmail(String email);
    java.util.Optional<Member> findByEmail(String email);
    List<Member> findAllByStatusOrderByCreatedAtDesc(MemberStatus status);
}
