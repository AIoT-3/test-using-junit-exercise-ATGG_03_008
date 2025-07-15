package com.nhnacademy.member.repository.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.MemberRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class MemoryMemberRepository implements MemberRepository {

    private final Map<String, Member> memberMap = new ConcurrentHashMap<>();

    @Override
    public Member save(Member member) {
        memberMap.put(member.getId(), member);
        return member;
    }

    @Override
    public Optional<Member> findById(String id) {
        return Optional.ofNullable(memberMap.get(id));
    }

    @Override
    public Member update(Member member) {
        memberMap.put(member.getId(), member);
        return member;
    }

    @Override
    public void deleteById(String id) {
        memberMap.remove(id);
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(memberMap.values());
    }

    @Override
    public boolean existsByEmail(String email) {
        return memberMap.values().stream()
                .anyMatch(member -> member.getEmail().equals(email));
    }
}
