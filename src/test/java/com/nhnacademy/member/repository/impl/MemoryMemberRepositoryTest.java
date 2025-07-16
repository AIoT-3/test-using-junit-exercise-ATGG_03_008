package com.nhnacademy.member.repository.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.MemberRepository;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class MemoryMemberRepositoryTest {
    static MemberRepository memberRepository;

    @BeforeAll
    static void setUp() {
        memberRepository = new MemoryMemberRepository();
    }

    @Test
    @Order(1)
    @DisplayName("회원 저장 성공")
    void save_success() {
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        Member savedMember = memberRepository.save(member);
        assertEquals(member, savedMember);
    }

    @Test
    @Order(2)
    @DisplayName("회원 아이디로 조회 성공")
    void findById_success() {
        Optional<Member> member = memberRepository.findById("marco");
        assertTrue(member.isPresent());
        assertEquals("marco", member.get().getId());
    }

    @Test
    @Order(3)
    @DisplayName("회원 정보 수정 성공")
    void update_success() {
        Member member = new Member("marco", "newpassword123", "마르코", "marco@nhnacademy.com", 31);
        Member updatedMember = memberRepository.update(member);
        assertEquals(31, updatedMember.getAge());
    }

    @Test
    @Order(4)
    @DisplayName("전체 회원 목록 조회")
    void findAll_success() {
        List<Member> members = memberRepository.findAll();
        assertFalse(members.isEmpty());
        assertEquals(1, members.size());
    }

    @Test
    @Order(5)
    @DisplayName("회원 삭제 성공")
    void deleteById_success() {
        memberRepository.deleteById("marco");
        Optional<Member> deletedMember = memberRepository.findById("marco");
        assertTrue(deletedMember.isEmpty());
    }


    @Test
    @Order(6)
    @DisplayName("아이디 존재 여부 체크 - 존재하지 않는 경우")
    void existsById_nonExistentId_returnsFalse() {
        assertFalse(memberRepository.existsById("non-existent-id"));
    }

    @Test
    @Order(7)
    @DisplayName("아이디 존재 여부 체크 - 존재하는 경우")
    void existsById_existingId_returnsTrue() {
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        memberRepository.save(member);
        assertTrue(memberRepository.existsById("marco"));
    }


    @Test
    @Order(8)
    @DisplayName("이메일 중복 체크 - 중복된 경우")
    void existsByEmail_duplicateEmail_returnsTrue() {
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        memberRepository.save(member);
        assertTrue(memberRepository.existsByEmail("marco@nhnacademy.com"));
    }

    @Test
    @Order(9)
    @DisplayName("이메일 존재 여부 체크 - 존재하지 않는 경우")
    void existsByEmail_nonExistentEmail_returnsFalse() {
        assertFalse(memberRepository.existsByEmail("non-existent@email.com"));
    }


}