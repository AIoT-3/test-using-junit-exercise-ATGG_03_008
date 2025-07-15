package com.nhnacademy.member.test;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.impl.MemoryMemberRepository;
import com.nhnacademy.member.service.MemberService;
import com.nhnacademy.member.service.impl.MemberServiceImpl;

import java.util.List;

/**
 * 회원 관리 시스템의 테스트 케이스를 포함하는 클래스입니다.
 * 회원 생성, 조회, 수정, 삭제 및 전체 조회 기능을 테스트합니다.
 */
public class TestCase1 {

    /**
     * 새로운 회원을 생성하는 테스트를 수행합니다.
     * 회원을 생성하고 저장된 정보가 올바른지 확인합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testCreateMember(MemberService memberService) {

        /** TODO#4-1 다음 메시지가 출력될 수 있도록 구현 합니다.
         * Create Member Test:
         * Expected ID: marco1, Actual ID: marco1
         * Expected Name: 마르코, Actual Name: 마르코
         * Expected Email: marco1@nhnacademy.com, Actual Email: marco1@nhnacademy.com
         * Expected Age: 30, Actual Age: 30
         */

        Member member = new Member("marco1", "password123", "마르코", "marco1@nhnacademy.com", 30);
        memberService.createMember(member);
        Member savedMember = memberService.getMember("marco1");

        System.out.println("\nCreate Member Test:");
        System.out.println("Expected ID: %s, Actual ID: %s".formatted(member.getId(), savedMember.getId()));
        System.out.println("Expected Name: %s, Actual Name: %s".formatted(member.getName(), savedMember.getName()));
        System.out.println("Expected Email: %s, Actual Email: %s".formatted(member.getEmail(), savedMember.getEmail()));
        System.out.println("Expected Age: %d, Actual Age: %d".formatted(member.getAge(), savedMember.getAge()));

    }

    /**
     * 회원 조회 테스트를 수행합니다.
     * 특정 ID로 회원을 조회하고 결과를 출력합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testGetMember(MemberService memberService) {
        /** TODO#4-2 다음 메시지가 출력될 수 있도록 구현 합니다.
         * Get Member Test:
         * Found member: true
         * Member ID: marco1
         * Member Name: 마르코
         * Member Email: marco1@nhnacademy.com
         * Member Age: 30
         */
        Member member = memberService.getMember("marco1");
        System.out.println("\nGet Member Test:");
        System.out.println("Found member: " + (member != null));
        if (member != null) {
            System.out.println("Member ID: " + member.getId());
            System.out.println("Member Name: " + member.getName());
            System.out.println("Member Email: " + member.getEmail());
            System.out.println("Member Age: " + member.getAge());
        }
    }

    /**
     * 회원 정보 수정 테스트를 수행합니다.
     * 기존 회원의 정보를 수정하고 변경된 정보가 올바른지 확인합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testUpdateMember(MemberService memberService) {
        /** TODO#4-3 다음 메시지가 출력될 수 있도록 구현 합니다.
         * Update Member Test:
         * Expected Name: 마르코2, Actual Name: 마르코2
         * Expected Email: marco2@nhnacademy.com, Actual Email: marco2@nhnacademy.com
         * Expected Age: 31, Actual Age: 31
         */

        Member updatedMember = new Member("marco1", "newpassword", "마르코2", "marco2@nhnacademy.com", 31);
        memberService.updateMember(updatedMember);
        Member retrievedMember = memberService.getMember("marco1");

        System.out.println("\nUpdate Member Test:");
        System.out.println("Expected Name: %s, Actual Name: %s".formatted(updatedMember.getName(), retrievedMember.getName()));
        System.out.println("Expected Email: %s, Actual Email: %s".formatted(updatedMember.getEmail(), retrievedMember.getEmail()));
        System.out.println("Expected Age: %d, Actual Age: %d".formatted(updatedMember.getAge(), retrievedMember.getAge()));
    }

    /**
     * 회원 삭제 테스트를 수행합니다.
     * 특정 회원을 삭제하고 실제로 삭제되었는지 확인합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testDeleteMember(MemberService memberService) {
        /** TODO#4-4 다음 메시지가 출력될 수 있도록 구현 합니다.
         * Delete Member Test:
         * Member successfully deleted: true
         */
        memberService.deleteMember("marco1");
        Member deletedMember = memberService.getMember("marco1");

        System.out.println("\nDelete Member Test:");
        System.out.println("Member successfully deleted: " + (deletedMember == null));
    }

    /**
     * 전체 회원 조회 테스트를 수행합니다.
     * 여러 회원을 생성하고 모든 회원 목록을 조회합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testGetAllMembers(MemberService memberService) {

        /**  TODO#4-5 다음 메시지가 출력될 수 있도록 구현 합니다.
         * Get All Members Test:
         * Number of members: 2
         * Member ID: test2
         * Member Name: 테스트2
         * Member Email: test2@nhnacademy.com
         * Member Age: 30
         * Member ID: test1
         * Member Name: 테스트1
         * Member Email: test1@nhnacademy.com
         * Member Age: 25
         */

        Member member1 = new Member("test1", "password1", "테스트1", "test1@nhnacademy.com", 25);
        Member member2 = new Member("test2", "password2", "테스트2", "test2@nhnacademy.com", 30);

        memberService.createMember(member1);
        memberService.createMember(member2);

        List<Member> allMembers = memberService.getAllMembers();

        System.out.println("\nGet All Members Test:");
        System.out.println("Number of members: " + allMembers.size());
        allMembers.forEach(member -> {
            System.out.println("Member ID: " + member.getId());
            System.out.println("Member Name: " + member.getName());
            System.out.println("Member Email: " + member.getEmail());
            System.out.println("Member Age: " + member.getAge());
        });
    }

    public static void main(String[] args) {
        /**
         * TODO#4-0 테스트 메서드가 순서대로 실행 됩니다.
         * MemberService 객체를 생성 합니다.
         */
        MemberService memberService = new MemberServiceImpl(new MemoryMemberRepository());

        testCreateMember(memberService);

        testGetMember(memberService);

        testUpdateMember(memberService);

        testDeleteMember(memberService);

        testGetAllMembers(memberService);
    }


}
