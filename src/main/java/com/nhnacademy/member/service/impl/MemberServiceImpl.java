package com.nhnacademy.member.service.impl;


import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.exception.DuplicateMemberEmailException;
import com.nhnacademy.member.exception.DuplicateMemberIdException;
import com.nhnacademy.member.exception.MemberNotFoundException;
import com.nhnacademy.member.repository.MemberRepository;
import com.nhnacademy.member.service.MemberService;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;


/**
 * 회원 서비스의 구현체 클래스입니다.
 * 회원과 관련된 비즈니스 로직을 처리합니다.
 */
public class MemberServiceImpl implements MemberService {
    private final MemberRepository memberRepository;

    /**
     * MemberServiceImpl 생성자
     *
     * @param memberRepository 회원 저장소 구현체
     */
    public MemberServiceImpl(MemberRepository memberRepository) {
        //외부에서 생성된 MemberRepository를 주입 받습니다.
        this.memberRepository = memberRepository;
    }

    /**
     * 새로운 회원을 생성합니다.
     * 회원 ID와 이메일의 중복 여부를 검사합니다.
     *
     * @param member 생성할 회원 정보
     * @throws DuplicateMemberIdException ID가 이미 존재할 경우 발생
     * @throws DuplicateMemberEmailException 이메일이 이미 존재할 경우 발생
     */
    @Override
    public void createMember(Member member) {
        // ID 중복 검사
        if (memberRepository.existsById(member.getId())) {
            throw new DuplicateMemberIdException();
        }

        // 이메일 중복 검사
        if (memberRepository.existsByEmail(member.getEmail())) {
            throw new DuplicateMemberEmailException();
        }

        memberRepository.save(member);
    }

    /**
     * ID로 회원을 조회합니다.
     *
     * @param id 조회할 회원의 ID
     * @return 조회된 회원 정보
     * @throws MemberNotFoundException 회원이 존재하지 않을 경우 발생
     */
    @Override
    public Member getMember(String id) {
        return memberRepository.findById(id)
                .orElseThrow(MemberNotFoundException::new);
    }

    /**
     * 모든 회원 목록을 조회하고 나이 기준 내림차순으로 정렬합니다.
     *
     * @return 나이 기준 내림차순으로 정렬된 전체 회원 목록
     */
    @Override
    public List<Member> getAllMembers() {
        //List<Member> members = new ArrayList<>(memberRepository.findAll());
        List<Member> members = memberRepository.findAll();

        if(!members.isEmpty()) {
            members.sort(Comparator.comparing(Member::getAge).reversed());
        }
        return members;
    }

    /**
     * 회원 정보를 업데이트합니다.
     * 회원의 존재 여부와 이메일 중복 여부를 검사합니다.
     *
     * @param member 업데이트할 회원 정보
     * @return 업데이트된 회원 정보
     * @throws MemberNotFoundException 회원이 존재하지 않을 경우 발생
     * @throws DuplicateMemberEmailException 다른 회원이 이미 사용 중인 이메일로 변경 시도할 경우 발생
     */
    @Override
    public Member updateMember(Member member) {
        // 회원 존재 여부 확인
        Member existingMember = memberRepository.findById(member.getId())
                .orElseThrow(MemberNotFoundException::new);

        // 이메일 변경 시 중복 확인 (자신의 이메일은 제외)
        if (!Objects.equals(existingMember.getEmail(), member.getEmail())
                && memberRepository.existsByEmail(member.getEmail())) {
            throw new DuplicateMemberEmailException();
        }

        return memberRepository.update(member);
    }

    /**
     * ID로 회원을 삭제합니다.
     * 회원의 존재 여부를 먼저 확인합니다.
     *
     * @param id 삭제할 회원의 ID
     * @throws MemberNotFoundException 회원이 존재하지 않을 경우 발생
     */
    @Override
    public void deleteMember(String id) {
        // 회원 존재 여부 확인
        if (memberRepository.findById(id).isEmpty()) {
            throw new MemberNotFoundException();
        }

        memberRepository.deleteById(id);
    }
}
