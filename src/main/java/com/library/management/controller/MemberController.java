package com.library.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.library.management.entity.Member;
import com.library.management.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public Member saveMember(@RequestBody Member member) {
        return memberService.saveMember(member);
    }
    
    @GetMapping
    public List<Member> getAllMembers(){
    	return memberService.getAllMembers();
    }
    
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }
    
    @PutMapping("/{id}")
    public Member updateMember(
            @PathVariable Long id,
            @RequestBody Member member) {

        return memberService.updateMember(id, member);
    }
    
    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable Long id) {
    	memberService.deleteMember(id);
    	
    	return "Member deleted successully";
    }
}