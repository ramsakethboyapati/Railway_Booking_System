package com.railway.main;

import com.railway.model.*;
import com.railway.service.*;
import com.railway.exception.*;
import java.util.*;

//MAIN CLASS - contains menu-driven console program
public class RailwayReservationSystem {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        TrainService trainService = new TrainService();
	        BookingService bookingService = new BookingService();

	        int choice;

	        do {
	            System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");
	            System.out.println("1. Search Train");
	            System.out.println("2. Check Seat Availability");
	            System.out.println("3. Book Ticket");
	            System.out.println("4. Cancel Ticket");
	            System.out.println("5. Check Ticket Status");
	            System.out.println("6. Show All Trains");
	            System.out.println("7. Show All Bookings");
	            System.out.println("0. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
	            sc.nextLine(); // clear buffer

	            switch (choice) {

	                case 1: // Train Search
	                    System.out.print("Enter Source: ");
	                    String src = sc.nextLine();
	                    System.out.print("Enter Destination: ");
	                    String dest = sc.nextLine();

	                    List<Train> trains = trainService.searchTrains(src, dest);
	                    if (trains.isEmpty()) {
	                        System.out.println("No trains found for this route.");
	                    } else {
	                        System.out.println("\n--- Trains Available ---");
	                        for (Train t : trains) System.out.println(t);
	                    }
	                    break;

	                case 2: // Seat Availability
	                    System.out.print("Enter Train ID: ");
	                    String tid = sc.nextLine();
	                    trainService.checkSeatAvailability(tid);
	                    break;

	                case 3: // Ticket Booking
	                    System.out.print("Enter Train ID to book: ");
	                    String bookTrainId = sc.nextLine();
	                    Train train = trainService.getTrainById(bookTrainId);

	                    if (train == null) {
	                        System.out.println("Invalid Train ID.");
	                        break;
	                    }

	                    System.out.print("Enter Passenger Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Enter Gender: ");
	                    String gender = sc.nextLine();

	                    Passenger passenger = new Passenger(name, age, gender);

	                    try {
	                        Ticket ticket = bookingService.bookTicket(passenger, train);
	                        System.out.println("\nTicket Booked Successfully!");
	                        System.out.println(ticket);
	                    } catch (SeatNotAvailableException e) {
	                        System.out.println("Booking Failed: " + e.getMessage());
	                    }
	                    break;

	                case 4: // Cancellation
	                    System.out.print("Enter Ticket ID to cancel: ");
	                    String cancelId = sc.nextLine();
	                    try {
	                        bookingService.cancelTicket(cancelId);
	                    } catch (TicketNotFoundException e) {
	                        System.out.println("Error: " + e.getMessage());
	                    }
	                    break;

	                case 5: // Ticket Status
	                    System.out.print("Enter Ticket ID: ");
	                    String statusId = sc.nextLine();
	                    try {
	                        bookingService.checkTicketStatus(statusId);
	                    } catch (TicketNotFoundException e) {
	                        System.out.println("Error: " + e.getMessage());
	                    }
	                    break;

	                case 6:
	                    trainService.displayAllTrains();
	                    break;

	                case 7:
	                    bookingService.displayAllBookings();
	                    break;

	                case 0:
	                    System.out.println("Thank you for using Railway Reservation System!");
	                    break;

	                default:
	                    System.out.println("Invalid choice, try again.");
	            }

	        } while (choice != 0);

	        sc.close();
	    }
	}


