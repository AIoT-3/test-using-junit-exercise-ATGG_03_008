package com.nhnacademy.member.service;

import com.nhnacademy.member.domain.Member;

import java.util.List;
//TODO#3-0 MemberService 인터페이스 입니다.
public interface MemberService {

    void createMember(Member member);
    
    Member getMember(String id);

    List<Member> getAllMembers();

    void updateMember(Member member);

    void deleteMember(String id);

}
