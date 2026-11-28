package com.it.score;

public class ClassText {
    public static void main(String[] args) {
        SchoolClass c = new SchoolClass("Class A", 1, "Teacher Zhang", 30);
        System.out.println(c.getClassName());
        System.out.println(c.getClassId());
        System.out.println(c.getClassTeacher());
        System.out.println(c.getClassStudentNum());
    }
}
