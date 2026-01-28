package entity;

import java.time.LocalDateTime;

public class Booking {

    //Customer id is auto generated
    private static int generateId = 1;

    private  int customerId;

    private int taxiId;

    private char pickup;

    private char drop;

    private int distance;

    private int fare;

    private LocalDateTime from;

    private LocalDateTime to;

    public Booking(int taxiId, char pickup, char drop, int fare){
        this.customerId = generateId++;
        this.taxiId = taxiId;
        this.pickup = pickup;
        this.drop = drop;
        this.distance = Math.abs(pickup-drop);
        this.fare = fare;
        this.from = LocalDateTime.now();
        this.to = this.from.plusHours(Math.abs(pickup-drop));
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public char getPickup() {
        return pickup;
    }

    public char getDrop() {
        return drop;
    }

    public int getDistance() {
        return distance;
    }

    public int getFare() {
        return fare;
    }

    public LocalDateTime getFrom() {
        return from;
    }

    public LocalDateTime getTo() {
        return to;
    }

}
