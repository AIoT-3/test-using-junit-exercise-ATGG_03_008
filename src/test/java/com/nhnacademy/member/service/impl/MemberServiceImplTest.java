package com.nhnacademy.member.service.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.exception.DuplicateMemberEmailException;
import com.nhnacademy.member.exception.DuplicateMemberIdException;
import com.nhnacademy.member.exception.MemberNotFoundException;
import com.nhnacademy.member.repository.MemberRepository;
import com.nhnacademy.member.service.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class MemberServiceImplTest {
    
    MemberService memberService;
    MemberRepository memberRepository;
    
    @BeforeEach
    void setUp() {
         memberRepository = Mockito.mock(MemberRepository.class);
         memberService = new MemberServiceImpl(memberRepository);
    }

    @Test
    @DisplayName("memberService가 MemberServiceImpl의 인스턴스인지 검증")
    void memberService_isInstanceOf_MemberServiceImpl() {
        assertInstanceOf(MemberServiceImpl.class, memberService);
    }

    @Test
    @DisplayName("중복된 회원 ID로 가입 시 예외 발생")
    void createMember_duplicateId_throwsException() {
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);

        when(memberRepository.existsById(anyString())).thenReturn(true);

        assertThrows(DuplicateMemberIdException.class, () ->
                memberService.createMember(member));
    }

    @Test
    @DisplayName("중복된 이메일로 가입 시 예외 발생")
    void createMember_duplicateEmail_throwsException() {
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        when(memberRepository.existsById(anyString())).thenReturn(false);
        when(memberRepository.existsByEmail(anyString())).thenReturn(true);

        assertThrows(DuplicateMemberEmailException.class, () ->
                memberService.createMember(member));
    }

    @Test
    @DisplayName("회원 생성 성공")
    void createMember_success() {

        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        when(memberRepository.existsById(anyString())).thenReturn(false);
        when(memberRepository.existsByEmail(anyString())).thenReturn(false);
        when(memberRepository.save(any(Member.class))).thenReturn(member);

        memberService.createMember(member);

        Mockito.verify(memberRepository).existsById(anyString());
        Mockito.verify(memberRepository).existsByEmail(anyString());
        Mockito.verify(memberRepository).save(any(Member.class));
        Mockito.verifyNoMoreInteractions(memberRepository);
    }

    @Test
    @DisplayName("존재하지 않는 회원 조회 시 예외 발생")
    void getMember_notFound_throwsException() {
        when(memberRepository.findById(anyString())).thenReturn(Optional.empty());
        assertThrows(MemberNotFoundException.class, () ->
                memberService.getMember("nonexistent"));
    }

    @Test
    @DisplayName("회원 조회 성공")
    void getMember_success() {
        
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        when(memberRepository.findById("marco")).thenReturn(Optional.of(member));
        
        Member foundMember = memberService.getMember("marco");
        
        assertAll(
                () -> assertEquals(member.getId(), foundMember.getId()),
                () -> assertEquals(member.getPassword(), foundMember.getPassword()),
                () -> assertEquals(member.getName(), foundMember.getName()),
                () -> assertEquals(member.getEmail(), foundMember.getEmail()),
                () -> assertEquals(member.getAge(), foundMember.getAge())
        );
    }

    @Test
    @DisplayName("전체 회원 조회 - 빈 리스트 반환")
    void getAllMembers_empty() {
        when(memberRepository.findAll()).thenReturn(List.of());
        List<Member> members = memberService.getAllMembers();
        assertTrue(members.isEmpty());
    }

    @Test
    @DisplayName("전체 회원 조회 - 나이 기준 내림차순 정렬")
    void getAllMembers_sortedByAgeDesc() {
        List<Member> members = new ArrayList<>(){{
            add(new Member("user1", "password123", "유저1", "user1@test.com", 20));
            add(new Member("user2", "password123", "유저2", "user2@test.com", 35));
            add(new Member("user3", "password123", "유저3", "user3@test.com", 25));
        }};

        when(memberRepository.findAll()).thenReturn(members);

        List<Member> result = memberService.getAllMembers();

        assertEquals(35, result.get(0).getAge());
        assertEquals(25, result.get(1).getAge());
        assertEquals(20, result.get(2).getAge());
    }


    @Test
    @DisplayName("존재하지 않는 회원 수정 시 예외 발생")
    void updateMember_notFound_throwsException() {
        Member member = new Member("nonexistent", "password123", "Name", "email@test.com", 25);
        when(memberRepository.findById(anyString())).thenReturn(Optional.empty());
        assertThrows(MemberNotFoundException.class, () -> memberService.updateMember(member));
    }

    @Test
    @DisplayName("중복된 이메일로 회원 수정 시 예외 발생")
    void updateMember_duplicateEmail_throwsException() {
        Member member = new Member("marco", "password123", "NewName", "existing@test.com", 25);
        Member update = new Member("marco", "password123", "NewName", "new-email@test.com", 25);
        when(memberRepository.findById(anyString())).thenReturn(Optional.of(member));
        when(memberRepository.existsByEmail(anyString())).thenReturn(true);
        assertThrows(DuplicateMemberEmailException.class, () -> memberService.updateMember(update));
    }

    @Test
    @DisplayName("회원 수정 성공")
    void updateMember_success() {
        Member existingMember = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        Member updatedMember = new Member("marco", "newpassword123", "마크", "mark@nhnacademy.com", 40);

        when(memberRepository.findById(anyString())).thenReturn(Optional.of(existingMember));
        when(memberRepository.existsByEmail(anyString())).thenReturn(false);
        when(memberRepository.update(any(Member.class))).thenReturn(updatedMember);

        Member result = memberService.updateMember(updatedMember);

        Mockito.verify(memberRepository).findById(anyString());
        Mockito.verify(memberRepository).existsByEmail(anyString());
        Mockito.verify(memberRepository).update(any(Member.class));

        assertAll(
                () -> assertEquals("marco", result.getId()),
                () -> assertEquals("newpassword123", result.getPassword()),
                () -> assertEquals("마크", result.getName()),
                () -> assertEquals("mark@nhnacademy.com", result.getEmail()),
                () -> assertEquals(40, result.getAge())
        );
    }

    @Test
    @DisplayName("존재하지 않는 회원 삭제 시 예외 발생")
    void deleteMember_notFound_throwsException() {
        when(memberRepository.findById(anyString())).thenReturn(Optional.empty());
        assertThrows(MemberNotFoundException.class, () ->
                memberService.deleteMember("nonexistent"));
    }

    @Test
    @DisplayName("회원 삭제 성공")
    void deleteMember_success() {
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        when(memberRepository.findById("marco")).thenReturn(Optional.of(member));

        memberService.deleteMember("marco");

        Mockito.verify(memberRepository).findById("marco");
        Mockito.verify(memberRepository).deleteById("marco");
    }

}