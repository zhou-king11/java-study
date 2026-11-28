package com.it.system;

/**
 * 学生实体类：只负责"存一个学生的数据"
 */
public class Student {

    private String name;   // 姓名
    private String id;     // 学号
    private double score;  // 成绩

    public Student() {
    }

    public Student(String name, String id, double score) {
        this.name = name;
        this.id = id;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score >= 0 && score <= 100) {
            this.score = score;
        }
    }

    public void show() {
        System.out.println("姓名：" + name + "   学号：" + id + "   成绩：" + score);
    }
}
