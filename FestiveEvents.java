package com.codegnan.oopexamples;

import java.util.Scanner;

public class FestiveEvents {
	    private static int totalTickets = 0;  // shared total tickets across all concerts
	    private int[] tickets;                // tickets for each concert

	    // Constructor to initialize the array
	    public FestiveEvents(int[] tickets) {
	        this.tickets = tickets;
	        for (int t : tickets) {
	            totalTickets += t;
	        }
	    }

	    // Static method: update total tickets sold across all concerts
	    public static void updateTotalTickets(int count) {
	        if (count >= 0 && totalTickets + count <= 5000) {
	            totalTickets += count;
	        }
	    }

	    // Non-static method: update tickets for a specific concert
	    public void updateConcertTickets(int index, int count) {
	        if (index >= 0 && index < tickets.length && count >= 0) {
	            if (tickets[index] + count <= 5000) {
	                tickets[index] += count;
	                totalTickets += count;
	            }
	        }
	    }

	    // Method to display results
	    public void displayTickets() {
	        for (int i = 0; i < tickets.length; i++) {
	            System.out.print(tickets[i]);
	            if (i < tickets.length - 1) System.out.print(" ");
	        }
	        System.out.println();
	    }

	    public static int getTotalTickets() {
	        return totalTickets;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        int n = sc.nextInt();
	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int index = sc.nextInt();
	        int staticTickets = sc.nextInt();
	        int instanceTickets = sc.nextInt();

	        FestiveEvents event = new FestiveEvents(arr);

	        // Update total tickets (static)
	        FestiveEvents.updateTotalTickets(staticTickets);

	        // Update specific concert (instance)
	        event.updateConcertTickets(index, instanceTickets);

	        // Output
	        System.out.println(FestiveEvents.getTotalTickets());
	        event.displayTickets();

	        sc.close();
	    }
	}


