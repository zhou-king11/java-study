package com.it.duotai;

public class Teacher extends Person{
    public Teacher(){
    }
    public Teacher(String name, String username, int password){
        super(name, username, password);
    }
    @Override
    public void work(){
        System.out.println("老师正在工作");
    }
}
