package com.railway.service;

import com.railway.model.Train;
import java.util.*;

// This class handles: TRAIN SEARCH + SEAT AVAILABILITY modules
public class TrainService {

	    // COLLECTION FRAMEWORK - HashMap used to store trains with trainId as key
	    private Map<String, Train> trainMap = new HashMap<>();

	    public TrainService() {
	        loadDummyTrains(); // preloading some trains so project runs directly
	    }

	    // Adding some sample trains (like a database)
	    private void loadDummyTrains() {
	        trainMap.put("T101", new Train("T101", "Godavari Express", "Hyderabad", "Vijayawada", 5, 450.0));
	        trainMap.put("T102", new Train("T102", "Charminar Express", "Hyderabad", "Chennai", 4, 800.0));
	        trainMap.put("T103", new Train("T103", "Konark Express", "Hyderabad", "Bhubaneswar", 3, 950.0));
	        trainMap.put("T104", new Train("T104", "Rajdhani Express", "Hyderabad", "Delhi", 6, 1500.0));
	    }

	    // MODULE 1: Train Search - search by source and destination
	    public List<Train> searchTrains(String source, String destination) {
	        List<Train> result = new ArrayList<>(); // ArrayList - another Collection

	        // Enhanced for loop over Map values (Collections concept)
	        for (Train train : trainMap.values()) {
	            if (train.getSource().equalsIgnoreCase(source) &&
	                train.getDestination().equalsIgnoreCase(destination)) {
	                result.add(train);
	            }
	        }
	        return result;
	    }

	    // MODULE: Seat Availability - check seats for a given train
	    public void checkSeatAvailability(String trainId) {
	        Train train = trainMap.get(trainId);
	        if (train == null) {
	            System.out.println("No train found with ID: " + trainId);
	        } else {
	            System.out.println("Available Seats in " + train.getTrainName() + ": " + train.getAvailableSeats());
	        }
	    }

	    public Train getTrainById(String trainId) {
	        return trainMap.get(trainId);
	    }

	    public void displayAllTrains() {
	        System.out.println("\n--- All Trains ---");
	        for (Train t : trainMap.values()) {
	            System.out.println(t);
	        }
	    }
	}
