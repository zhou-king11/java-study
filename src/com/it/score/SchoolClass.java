package com.it.score;

public class SchoolClass {
    private String className;
    private int classId;
    private String classTeacher;
    private int classStudentNum;

    public SchoolClass() {
    }

    public SchoolClass(String className, int classId, String classTeacher, int classStudentNum) {
        this.className = className;
        this.classId = classId;
        this.classTeacher = classTeacher;
        this.classStudentNum = classStudentNum;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public String getClassTeacher() {
        return classTeacher;
    }

    public void setClassTeacher(String classTeacher) {
        this.classTeacher = classTeacher;
    }

    public int getClassStudentNum() {
        return classStudentNum;
    }

    public void setClassStudentNum(int classStudentNum) {
        this.classStudentNum = classStudentNum;
    }
}
