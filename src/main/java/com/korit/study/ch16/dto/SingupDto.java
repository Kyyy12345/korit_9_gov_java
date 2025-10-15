package com.korit.study.ch16.dto;

import com.korit.study.ch16.entity.User;

public class SingupDto {
    private String username;
    private String password;
    private String name;

    public SingupDto(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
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

    public User toUser() { //signupDto -> User객체로 변환(Mapper pattern)
        return new User(0, username, password, name);
    }
}
