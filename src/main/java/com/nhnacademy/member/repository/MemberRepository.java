package com.nhnacademy.member.repository;

import com.nhnacademy.member.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    Member save(Member member);

    Optional<Member> findById(String id);

    Member update(Member member);

    void deleteById(String id);

    List<Member> findAll();

    boolean existsByEmail(String email);
}
