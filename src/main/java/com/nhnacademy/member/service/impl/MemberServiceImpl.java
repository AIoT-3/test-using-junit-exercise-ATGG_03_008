package com.nhnacademy.member.service.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.MemberRepository;
import com.nhnacademy.member.service.MemberService;

import java.util.List;

public class MemberServiceImpl implements MemberService {
    private final MemberRepository memberRepository;

    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public void createMember(Member member) {
        memberRepository.save(member);
    }

    @Override
    public Member getMember(String id) {
        return memberRepository.findById(id).orElse(null);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public void updateMember(Member member) {
        memberRepository.update(member);
    }

    @Override
    public void deleteMember(String id) {
        memberRepository.deleteById(id);
    }

}
