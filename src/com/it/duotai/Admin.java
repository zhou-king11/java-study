package com.it.duotai;

public class Admin extends Person{
    public Admin(){
    }
    public Admin(String name, String username, int password){
        super(name, username, password);
    }

    @Override
    public void work(){
        System.out.println("管理员工作管理网站");
    }
}
