package com.library.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.library.management.entity.Member;
import com.library.management.repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }
    
    public List<Member> getAllMembers(){
    	return memberRepository.findAll();
    }
    
    public Member getMemberById(Long id) {

        Optional<Member> optionalMember = memberRepository.findById(id);

        return optionalMember.orElse(null);
    }
    
    public Member updateMember(Long id, Member updatedMember) {

        Optional<Member> optionalMember = memberRepository.findById(id);

        if (optionalMember.isPresent()) {

            Member existingMember = optionalMember.get();

            existingMember.setName(updatedMember.getName());
            existingMember.setEmail(updatedMember.getEmail());
            existingMember.setPhoneNumber(updatedMember.getPhoneNumber());

            return memberRepository.save(existingMember);
        }

        return null;
    }
    
    public void deleteMember(@PathVariable Long id) {
    	memberRepository.deleteById(id);
    }
}