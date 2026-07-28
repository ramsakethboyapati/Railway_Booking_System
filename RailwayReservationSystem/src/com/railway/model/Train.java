package com.railway.model;

//This class represents a Train - shows use of ENCAPSULATION (private fields + public getters/setters)
public class Train {
	
	    private String trainId;
	    private String trainName;
	    private String source;
	    private String destination;
	    private int totalSeats;
	    private int availableSeats;
	    private double fare;

	    public Train(String trainId, String trainName, String source, String destination, int totalSeats, double fare) {
	        this.trainId = trainId;
	        this.trainName = trainName;
	        this.source = source;
	        this.destination = destination;
	        this.totalSeats = totalSeats;
	        this.availableSeats = totalSeats; // initially all seats are available
	        this.fare = fare;
	    }

	    // Getters and Setters
	    public String getTrainId() { return trainId; }
	    public String getTrainName() { return trainName; }
	    public String getSource() { return source; }
	    public String getDestination() { return destination; }
	    public int getTotalSeats() { return totalSeats; }
	    public int getAvailableSeats() { return availableSeats; }
	    public double getFare() { return fare; }

	    public void reduceSeat() { this.availableSeats--; }
	    public void increaseSeat() { this.availableSeats++; }

	    @Override
	    public String toString() {
	        return "Train ID: " + trainId + " | Name: " + trainName +
	               " | " + source + " -> " + destination +
	               " | Available Seats: " + availableSeats + "/" + totalSeats +
	               " | Fare: Rs." + fare;
	    }
	}

