package com.org.memberservice.config;

import com.org.memberservice.domain.MemberGrade;
import com.org.memberservice.domain.Menu;
import com.org.memberservice.repository.MemberGradeRepository;
import com.org.memberservice.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class InitialDataConfig {
    @Bean
    CommandLineRunner seed(MemberGradeRepository grades, MenuRepository menus) {
        return args -> {
            if (grades.count() == 0) {
                grades.saveAll(List.of(
                        MemberGrade.builder().name("일반").level(1).description("일반 회원").build(),
                        MemberGrade.builder().name("우수").level(2).description("우수 회원").build(),
                        MemberGrade.builder().name("관리자").level(9).description("관리자").build()
                ));
            }
            if (menus.count() == 0) {
                menus.saveAll(List.of(
                        menu("DASHBOARD", "대시보드", "/dashboard", 1),
                        menu("MEMBER", "회원 관리", "/members", 2),
                        menu("REPORT", "리포트", "/reports", 3)
                ));
            }
        };
    }

    private Menu menu(String code, String name, String path, int sortOrder) {
        return Menu.builder().code(code).name(name).path(path).sortOrder(sortOrder).enabled(true).build();
    }
}
