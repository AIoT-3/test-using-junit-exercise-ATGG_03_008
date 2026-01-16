package com.nhnacademy.member.repository;

import com.nhnacademy.member.domain.Member;

import java.util.List;
import java.util.Optional;
// Member 객체를 저장하기 위한 인터페이스입니다.
public interface MemberRepository {
    Member save(Member member);

    Optional<Member> findById(String id);

    Member update(Member member);

    void deleteById(String id);

    List<Member> findAll();

    boolean existsByEmail(String email);

    boolean existsById(String id);
}
