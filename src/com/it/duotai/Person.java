package com.it.duotai;

public class Person {
    private String name;
    private String username;
    private int password;


    public Person() {
    }

    public Person(String name, String username, int password) {
        this.name = name;
        this.username = username;
        this.password = password;
    }
    public String getName() {
        return name;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }



    public void work() {
        System.out.println("每个人都要工作");
    }
}
