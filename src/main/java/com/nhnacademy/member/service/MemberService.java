package com.nhnacademy.member.service;

import com.nhnacademy.member.domain.Member;

import java.util.List;

public interface MemberService {

    void createMember(Member member);
    
    Member getMember(String id);

    List<Member> getAllMembers();

    void updateMember(Member member);

    void deleteMember(String id);

}
