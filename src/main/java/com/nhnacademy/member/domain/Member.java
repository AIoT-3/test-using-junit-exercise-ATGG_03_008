package com.nhnacademy.member.domain;

public class Member {

    private final String id;
    private final String password;
    private final String name;
    private final String email;
    private final int age;

    // 비밀번호 검증 정규표현식 : 영문 + 숫자 조합, 8~20자
    private final static String PASSWORD_PATTERN = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$";

    public Member(String id, String password, String name, String email, int age) {
        this.id = id;
        this.password = password;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }
}
