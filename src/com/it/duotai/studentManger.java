package com.it.duotai;

public class studentManger {
    public void register(Person person){
        System.out.println("姓名为"+person.getName()+"的用户注册成功，账号为"+person.getUsername()+"，密码为"+person.getPassword());
        person.work();
    }
}
