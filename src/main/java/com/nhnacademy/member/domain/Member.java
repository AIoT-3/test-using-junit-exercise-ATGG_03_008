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
        if (id == null) {
            throw new IllegalArgumentException("아이디는 필수 입력값입니다.");
        }

        if( password == null){
            throw new IllegalArgumentException("비밀번호는 필수 입력값입니다.");
        } else if( password.length() < 8){
            throw new IllegalArgumentException("비밀번호는 8자 이상이어야 합니다.");
        } else if (password.length() > 20) {
            throw new IllegalArgumentException("비밀번호는 20자 이하여야 합니다.");
        } else if (!password.matches(PASSWORD_PATTERN)){
            throw new IllegalArgumentException("비밀번호는 영문과 숫자를 모두 포함해야 합니다.");
        }

        if(name == null){
            throw new IllegalArgumentException("이름은 필수 입력값입니다.");
        }

        if(!email.matches("^[A-Za-z]+@[A-Za-z]+\\.[A-Za-z]+$")){
            throw new IllegalArgumentException("올바른 이메일 형식이 아닙니다.");
        }

        if(age < 0 ){
            throw new IllegalArgumentException("나이는 0보다 작을 수 없습니다.");
        }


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
