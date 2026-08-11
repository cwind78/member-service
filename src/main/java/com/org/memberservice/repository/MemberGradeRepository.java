package com.org.memberservice.repository;

import com.org.memberservice.domain.MemberGrade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberGradeRepository extends JpaRepository<MemberGrade, Long> { }
