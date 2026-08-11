package com.org.memberservice.mcp;

import com.org.memberservice.dto.MemberRequests;
import com.org.memberservice.dto.MemberResponses;
import com.org.memberservice.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MemberMcpTools {

    private final MemberService memberService;

    @McpTool(name = "list_members", description = "List active members, optionally including withdrawn members.")
    public List<MemberResponses.Detail> listMembers(
            @McpToolParam(description = "Whether to include withdrawn members", required = false)
            Boolean includeWithdrawn) {
        return memberService.list(Boolean.TRUE.equals(includeWithdrawn));
    }

    @McpTool(name = "get_member", description = "Get a member by email address.")
    public MemberResponses.Detail getMember(
            @McpToolParam(description = "Member email address", required = true) String email) {
        return memberService.detailByEmail(email);
    }

    @McpTool(name = "create_member", description = "Create a new member.")
    public MemberResponses.Detail createMember(
            @McpToolParam(description = "Member email", required = true) String email,
            @McpToolParam(description = "Member name", required = true) String name,
            @McpToolParam(description = "Member phone number", required = false) String phone,
            @McpToolParam(description = "Grade ID", required = true) Long gradeId) {
        return memberService.create(new MemberRequests.Create(email, name, phone, gradeId));
    }

    @McpTool(name = "update_member_grade", description = "Update a member's grade using their email address.")
    public MemberResponses.Detail updateMemberGrade(
            @McpToolParam(description = "Member email address", required = true) String email,
            @McpToolParam(description = "New grade ID", required = true) Long gradeId) {
        return memberService.updateGrade(email, gradeId);
    }
}
