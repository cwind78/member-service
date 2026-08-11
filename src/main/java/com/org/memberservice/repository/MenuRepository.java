package com.org.memberservice.repository;

import com.org.memberservice.domain.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Long> { }
