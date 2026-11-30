package com.it.duotai;

public class Student extends Person{
    public Student(){
    }
    public Student(String name, String username, int password){
        super(name, username, password);
    }
    public void study(){
        System.out.println("学生正在学习");
    }
}
