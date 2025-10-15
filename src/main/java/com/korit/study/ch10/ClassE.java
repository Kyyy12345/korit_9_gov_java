package com.korit.study.ch10;

public class ClassE {
    String name;
    int age;
    String address;

    public ClassE(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }


    // toString()
    public String toString() {
        return "name: " + name + ", age: " + age + ", address: " + address;
    }
}
