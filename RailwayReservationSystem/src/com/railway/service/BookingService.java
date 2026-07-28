package com.railway.service;

import com.railway.model.*;
import com.railway.exception.*;
import java.util.*;
//This class handles: TICKET BOOKING + CANCELLATION + TICKET STATUS modules

public class BookingService {

	    // HashMap to store all booked tickets - ticketId as key (Collections concept)
	    private Map<String, Ticket> ticketMap = new HashMap<>();
	    private int ticketCounter = 1000; // used to auto-generate ticket IDs

	    // MODULE 2: Ticket Booking
	    public Ticket bookTicket(Passenger passenger, Train train) throws SeatNotAvailableException {
	        if (train.getAvailableSeats() <= 0) {
	            // custom exception thrown when no seats left
	            throw new SeatNotAvailableException("Sorry, no seats available in train " + train.getTrainName());
	        }

	        String ticketId = "TCK" + (++ticketCounter);
	        Ticket ticket = new Ticket(ticketId, passenger, train);

	        train.reduceSeat();               // reduce seat count in Train object
	        ticketMap.put(ticketId, ticket);  // store ticket in HashMap

	        return ticket;
	    }

	    // MODULE 4: Cancellation
	    public void cancelTicket(String ticketId) throws TicketNotFoundException {
	        Ticket ticket = ticketMap.get(ticketId);

	        if (ticket == null) {
	            throw new TicketNotFoundException("No ticket found with ID: " + ticketId);
	        }

	        if (ticket.getStatus() == TicketStatus.CANCELLED) {
	            System.out.println("This ticket is already cancelled.");
	            return;
	        }

	        ticket.setStatus(TicketStatus.CANCELLED);
	        ticket.getTrain().increaseSeat(); // give back the seat
	        System.out.println("Ticket " + ticketId + " cancelled successfully.");
	    }

	    // MODULE 5: Ticket Status
	    public void checkTicketStatus(String ticketId) throws TicketNotFoundException {
	        Ticket ticket = ticketMap.get(ticketId);
	        if (ticket == null) {
	            throw new TicketNotFoundException("No ticket found with ID: " + ticketId);
	        }
	        System.out.println("\n--- Ticket Status ---");
	        System.out.println(ticket);
	    }

	    public void displayAllBookings() {
	        if (ticketMap.isEmpty()) {
	            System.out.println("No bookings yet.");
	            return;
	        }
	        System.out.println("\n--- All Bookings ---");
	        for (Ticket t : ticketMap.values()) {
	            System.out.println(t);
	            System.out.println("------------------------");
	        }
	    }
	}
