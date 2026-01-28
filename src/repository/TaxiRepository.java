package repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import entity.Booking;
import entity.Taxi;

public class TaxiRepository {

    List<Taxi> taxis = new ArrayList<>();

    public void addTaxi(Taxi taxi){
        taxis.add(taxi);
    }

    public void getAllBookings(){

        for(Taxi taxi: taxis){
            System.out.println("+--------------+----------+---------+-------+-------+");
            System.out.println("| CustomerID   | TaxiID   | Pickup  | Drop  | Fare  |");
            System.out.println("+--------------+----------+---------+-------+-------+");
            for(Booking booking: taxi.getBooking()){
                System.out.printf("| %-12s | %-8s | %-7s | %-5s | %-5s |\n",
                 booking.getCustomerId(), booking.getTaxiId(),
                  booking.getPickup(), booking.getDrop(), booking.getFare());
                  System.out.println("+--------------+----------+---------+-------+-------+");
            }
            System.out.println("\nTotal Earnings: "+ taxi.getEarnings()+"\n");
            
        }
    }

    public void getBooking(Booking booking){
        System.out.println("+--------------+----------+---------+-------+-------+");
        System.out.println("| CustomerID   | TaxiID   | Pickup  | Drop  | Fare  |");
        System.out.println("+--------------+----------+---------+-------+-------+");
        System.out.printf("| %-12s | %-8s | %-7s | %-5s | %-5s |\n",
            booking.getCustomerId(), booking.getTaxiId(),
            booking.getPickup(), booking.getDrop(), booking.getFare());
        System.out.println("+--------------+----------+---------+-------+-------+");
    }

    public void bookTaxi(Taxi taxi, Booking booking){
        taxi.addBooking(booking);   
        taxi.setCurrentLocation(booking.getDrop());
        taxi.setFreeTime(booking.getTo());
        taxi.setEarnings(taxi.getEarnings()+booking.getFare());
    }

    public List<Taxi> getAllTaxis(){
        return taxis;
    }

    public boolean isExist(){
        return !taxis.isEmpty();
    }

    public boolean isAvailable(Taxi taxi, LocalDateTime pickupTime){
        return pickupTime.isAfter(taxi.getFreeTime());
    }

}
