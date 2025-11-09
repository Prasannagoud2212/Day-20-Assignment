package com.codegnan.oopexamples;

import java.util.Scanner;

public class AttendeeTracker {
	    private static int totalAttendees = 0; // shared across all events
	    private int eventAttendees = 0;        // for each specific event

	    // Static method to update total attendees across all events
	    public static void updateTotalAttendees(int count) {
	        if (count >= 0 && totalAttendees + count <= 300) {
	            totalAttendees += count;
	        }
	    }

	    // Non-static method to update attendees for a specific event
	    public void updateEventAttendees(int count) {
	        if (count >= 0 && eventAttendees + count <= 300) {
	            eventAttendees += count;
	        }
	    }

	    // Getters to print final results
	    public static int getTotalAttendees() {
	        return totalAttendees;
	    }

	    public int getEventAttendees() {
	        return eventAttendees;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int staticAttendees = sc.nextInt();
	        int instanceAttendees = sc.nextInt();

	        AttendeeTracker.updateTotalAttendees(staticAttendees); // update static count

	        AttendeeTracker event = new AttendeeTracker(); // create one event
	        event.updateEventAttendees(instanceAttendees); // update for that event

	        System.out.println(AttendeeTracker.getTotalAttendees() + " " + event.getEventAttendees());
	        
	        sc.close();	  
	        }
	}


