package entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Taxi {

    //Taxi id would be auto generated
    private static int generateId = 1;

    private int id;

    private int earnings;

    private char currentLocation;

    List<Booking> booking = new ArrayList<>();

    private LocalDateTime freeTime;

    //Initial location can be set
    public Taxi(char currentLocation){
        this.currentLocation = currentLocation;
        this.freeTime = LocalDateTime.now();
        this.id = generateId++;
    }

    //Default starting point would be 'A'
    public Taxi(){
        this.currentLocation = 'A';
        this.freeTime = LocalDateTime.now();
        this.id = generateId++;
    }

    public int getId() {
        return id;
    }
    
    public int getEarnings() {
        return earnings;
    }

    public void setEarnings(int earnings) {
        this.earnings = earnings;
    }

    public char getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(char currentLocation) {
        this.currentLocation = currentLocation;
    }

    public List<Booking> getBooking() {
        return booking;
    }

    public void addBooking(Booking booking) {
        this.booking.add(booking);
    }

    public LocalDateTime getFreeTime() {
        return freeTime;
    }

    public void setFreeTime(LocalDateTime freeTime) {
        this.freeTime = freeTime;
    }

}

