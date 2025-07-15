package com.nhnacademy.member.domain;

public class Member {
    
    private final String id;
    private final String password;
    private final String name;
    private final String email;
    private final int age;

    public Member(String id, String password, String name, String email, int age) {
        //TODO#1-1 Member 생성자 구현
        this.id = id;
        this.password = password;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        //TODO#1-2 id를 반환 합니다.
        return id;
    }

    public String getPassword() {
        //TODO#1-3 password를 반환 합니다.
        return password;
    }

    public String getName() {
        //TODO#1-4 이름을 반환 합니다.
        return name;
    }

    public String getEmail() {
        //TODO#1-5 이메일을 반환 합니다.
        return email;
    }

    public int getAge() {
        //TODO#1-6 나이를 반환 합니다.
        return age;
    }

}
