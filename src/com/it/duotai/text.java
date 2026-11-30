package com.it.duotai;

public class text {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("张三");
        student.setUsername("zhangsan");
        student.setPassword(123456);
        System.out.println("姓名为" + student.getName() + "的用户注册成功，账号为" + student.getUsername() + "，密码为" + student.getPassword());
        student.study();

        Teacher teacher = new Teacher();
        teacher.setName("李四");
        teacher.setUsername("lisi");
        teacher.setPassword(123456);
        System.out.println("姓名为" + teacher.getName() + "的用户注册成功，账号为" + teacher.getUsername() + "，密码为" + teacher.getPassword());
        teacher.work();

    }
}