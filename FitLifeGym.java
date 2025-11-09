package com.codegnan.oopexamples;

import java.util.Scanner;
class FitLifeGym{

    // Method to display message based on steps
    public void trackSteps(int steps) {
        if (steps > 10000) {
            System.out.println("Excellent!");
        } else if (steps >= 5000) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep going!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int steps = sc.nextInt();

        // Create object and call method
        FitLifeGym tracker = new FitLifeGym();
        tracker.trackSteps(steps);

        sc.close();
    }
}