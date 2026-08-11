package com.org.memberservice.controller;

import com.org.memberservice.domain.MemberGrade;
import com.org.memberservice.domain.Menu;
import com.org.memberservice.repository.MemberGradeRepository;
import com.org.memberservice.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReferenceDataController {
    private final MemberGradeRepository gradeRepository;
    private final MenuRepository menuRepository;

    @GetMapping("/grades")
    public List<MemberGrade> grades() { return gradeRepository.findAll(); }

    @GetMapping("/menus")
    public List<Menu> menus() { return menuRepository.findAll(); }
}
