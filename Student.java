package org.example.test2;

public class Student {
    String name;
    int marksObtained;
    static String collegeName;
    static final int MAX_MARKS=100;

    public Student(String name, int marksObtained) {
        this.name = name;
        this.marksObtained = marksObtained;
    }
    public void printPercentage(){
        System.out.println("Percentage: "+String.format("%.2f",marksObtained/(double)MAX_MARKS*100)+"%");
    }

    public static void main(String[] args) {
        Student student1=new Student("Shubham",95);
        Student student2=new Student("Rahul",81);
        Student.collegeName="LPU";
        System.out.println("Name: "+student1.name);
        System.out.println("College Name: "+collegeName);
        System.out.println("Marks Obtained: "+student1.marksObtained);
        student1.printPercentage();
        System.out.println("Name: "+student2.name);
        System.out.println("College Name: "+collegeName);
        System.out.println("Marks Obtained: "+student2.marksObtained);
        student2.printPercentage();
    }
}
