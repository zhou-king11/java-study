package com.it.jicheng;

public class text {
    static void main(String[] args) {
        Student s = new Student();
        s.name = "张三";
        s.age = 18;
        s.grade = "一年级";
        System.out.println(s.name + " " + s.age + " " + s.grade);
        s.eat();
        s.study();
    }

}
