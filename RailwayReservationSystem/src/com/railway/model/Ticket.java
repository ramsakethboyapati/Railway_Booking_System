package com.railway.model;

//Ticket class links a Passenger + Train together
public class Ticket {
	
	    private String ticketId;
	    private Passenger passenger;
	    private Train train;
	    private TicketStatus status;

	    public Ticket(String ticketId, Passenger passenger, Train train) {
	        this.ticketId = ticketId;
	        this.passenger = passenger;
	        this.train = train;
	        this.status = TicketStatus.CONFIRMED; // default status when booked
	    }

	    public String getTicketId() { return ticketId; }
	    public Passenger getPassenger() { return passenger; }
	    public Train getTrain() { return train; }
	    public TicketStatus getStatus() { return status; }
	    public void setStatus(TicketStatus status) { this.status = status; }

	    @Override
	    public String toString() {
	        return "Ticket ID: " + ticketId +
	               "\n" + passenger +
	               "\nTrain: " + train.getTrainName() + " (" + train.getSource() + " -> " + train.getDestination() + ")" +
	               "\nStatus: " + status +
	               "\nFare Paid: Rs." + train.getFare();
	    }
	}


