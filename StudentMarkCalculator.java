package com.codegnan.oopexamples;

import java.util.Scanner;

public class StudentMarkCalculator {
	   static class Student {
	    String name;
	    int[] marks;

	    // Method to set student details
	    void setDetails(String n, int[] m) {
	        name = n;
	        marks = m;
	    }

	    // Method to calculate total marks
	    int calculateTotal() {
	        int total = 0;
	        for (int mark : marks) {
	            total += mark;
	        }
	        return total;
	    }

	    // Method to calculate average marks
	    double calculateAverage() {
	        int total = calculateTotal();
	        return (double) total / marks.length;
	    }

	    // Method to display details
	    void displayDetails() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Total Marks: " + calculateTotal());
	        System.out.printf("Average Marks: %.2f\n", calculateAverage());
	    }
	}

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input student name
	        System.out.print("Enter Student Name: ");
	        String name = sc.nextLine();

	        // Input number of subjects
	        System.out.print("Enter number of subjects: ");
	        int n = sc.nextInt();

	        // Input marks
	        int[] marks = new int[n];
	        System.out.println("Enter marks for " + n + " subjects:");
	        for (int i = 0; i < n; i++) {
	            marks[i] = sc.nextInt();
	        }

	        // Create Student object and display details
	        Student s = new Student();
	        s.setDetails(name, marks);
	        s.displayDetails();
	        sc.close();
	    }
}
