package com.lpu.javatest2;

public class ans4 {
    static class Student {
        public String name;
        public int marksObtained;
        static String collegeName = "LPU";
        final static int Max_marks = 100;
        public Student(String name, int marksObtained) {
            this.name = name;
            this.marksObtained = marksObtained;
        }
        public void printPercentage() {
            double percentage = ((double) marksObtained / Max_marks) * 100;
            System.out.println("Name: " + this.name);
            System.out.println("Colege: " + collegeName);
            System.out.println("Percentage: " + percentage);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student("Shubham", 77);
        Student s2 = new Student("Shubham1", 98);
        s1.printPercentage();
        s2.printPercentage();
    }
}
