package com.korit.study.ch14;

public class SingupDto {
    String username;
    String password;
    String name;

    public SingupDto(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    @Override
    public String toString() {
        return "SingupDto{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    User toUser() { //signupDto -> User객체로 변환(Mapper pattern)
        return new User(0, username, password, name);
    }
}
