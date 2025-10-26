/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
import java.util.ArrayList;

public class Student {
    private int student_id;
    private String student_name;
    private ArrayList<Integer> grades = new ArrayList<>();

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public void addGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
        } else {
            System.out.println("Invalid grade: " + grade);
        }
    }

    public void printGrades() {
        System.out.println("Grades: " + grades);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setStudent_id(1);
        s.setStudent_name("Kaushik");
        s.addGrade(85);
        s.addGrade(110); // Invalid grade
        s.addGrade(90);

        System.out.println("ID: " + s.getStudent_id());
        System.out.println("Name: " + s.getStudent_name());
        s.printGrades();
    }
}
