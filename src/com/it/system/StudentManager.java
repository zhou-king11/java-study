package com.it.system;

import java.util.Scanner;

/**
 * 学生成绩管理系统
 * <p>
 * 已实现：菜单、添加学生、查看全部
 * 待完成：按学号查找、成绩统计
 */
public class StudentManager {

    private static final int MAX = 50;          // 最多存 50 个学生
    private final Student[] students = new Student[MAX];
    private int count = 0;                      // 当前已存了多少人
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.start();
    }

    /**
     * 程序主循环：显示菜单 -> 读输入 -> 执行对应功能
     */
    public void start() {
        while (true) {
            printMenu();
            System.out.print("请选择：");
            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    showAll();
                    break;
                case "3":
                    findById();
                    break;
                case "4":
                    statistics();
                    break;
                case "5":
                    delectStudent();
                    break;
                case "6":
                    modifyStudent();
                    break;

                case "0":
                    System.out.println("再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("没有这个选项，请重新输入");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("========== 学生成绩管理系统 ==========");
        System.out.println("  1. 添加学生");
        System.out.println("  2. 查看全部学生");
        System.out.println("  3. 按学号查找");
        System.out.println("  4. 统计成绩");
        System.out.println("  5. 删除学生");
        System.out.println("  6. 修改学生成绩");
        System.out.println("  0. 退出");
        System.out.println("====================================");
    }

    // ==================== 已实现，可以作为模板 ====================

    /**
     * 添加学生：读入姓名、学号、成绩，放进数组
     */
    private void addStudent() {
        if (count >= MAX) {
            System.out.println("人数已满，无法继续添加");
            return;
        }

        System.out.print("姓名：");
        String name = scanner.nextLine().trim();
        System.out.print("学号：");
        String id = scanner.nextLine().trim();
        System.out.print("成绩：");
        double score = Double.parseDouble(scanner.nextLine().trim());

        students[count] = new Student(name, id, score);
        count++;
        System.out.println("添加成功！当前共 " + count + " 人");
    }

    /**
     * 查看全部学生：遍历数组的前 count 个元素
     */
    private void showAll() {
        if (count == 0) {
            System.out.println("还没有学生，先添加一个吧");
            return;
        }
        for (int i = 0; i < count; i++) {
            students[i].show();
        }
    }

    // ==================== 待你完成 ====================

    /**
     * 按学号查找
     * 提示：
     *   1. 提示用户输入学号
     *   2. 用 for 遍历 0 ~ count-1
     *   3. 用 getId().equals(输入学号) 判断，找到就 show() 然后 return
     *   4. 循环结束还没找到，打印"没有找到"
     */
    private void findById() {
        System.out.println("按学号查找");
        System.out.print("输入学号：");
        String id = scanner.nextLine().trim();
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equals(id)) {
                students[i].show();
                return;
            }
        }
        System.out.println("没有找到");
    }

    /**
     * 成绩统计
     * 提示：
     *   1. count == 0 时先提示"还没有学生"并 return
     *   2. 定义 sum、max、min，遍历数组累加和比较
     *   3. 输出平均分、最高分、最低分
     */
    private void statistics() {
        System.out.println("成绩统计");
        if (count == 0) {
            System.out.println("还没有学生");
            return;
        }
        double sum = 0;
        double max = students[0].getScore();
        double min = students[0].getScore();
        for (int i = 0; i < count; i++) {
            sum += students[i].getScore();
            if (students[i].getScore() > max) {
                max = students[i].getScore();
            }
            if (students[i].getScore() < min) {
                min = students[i].getScore();
            }
        }
        System.out.println("平均分：" + sum / count);
        System.out.println("最高分：" + max);
        System.out.println("最低分：" + min);
    }
    private void modifyStudent() {
        System.out.println("修改学生成绩");
        System.out.print("输入学号：");
        String id = scanner.nextLine().trim();
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equals(id)) {
                System.out.print("输入新成绩：");
                double score = Double.parseDouble(scanner.nextLine().trim());
                students[i].setScore(score);
                System.out.println("修改成功");
                if(students[i].getScore()==score){
                    System.out.println("修改成功");
                }else {
                    System.out.println("成绩必须在0-100之间，修改失败");
                return;
            }
        }
        System.out.println("没有找到");

        }
    }
    private void delectStudent() {
        System.out.println("删除学生");
        System.out.print("输入学号：");
        String id = scanner.nextLine().trim();
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equals(id)) {
                students[i] = null;
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[count - 1] = null;
                count--;
                System.out.println("删除成功");
                return;
            }
        }
        System.out.println("没有找到");
    }
}
