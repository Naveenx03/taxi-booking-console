package service;

import java.time.LocalDateTime;

import entity.Booking;
import entity.Taxi;
import repository.TaxiRepository;

public class TaxiService {

    TaxiRepository repo = new TaxiRepository();

    public void addTaxi(int count){
        if(count<=0){
            System.out.println("Taxi count must be greater than 0");
            System.out.println("Try again..");
            return;
        }
        for(int i=0; i<count; i++){
            Taxi newTaxi = new Taxi();
            repo.addTaxi(newTaxi);
        }
    }

    public void bookTaxi(char pickup, char drop){
        if(pickup<'A' || pickup>'F' || drop<'A' || drop>'F'){
            System.out.println("Enter valid location");
            System.out.println("Try again..");
            return;
        }

        if(pickup==drop){
            System.out.println("Pickup and Drop location cannot be same");
            System.out.println("Try again..");
            return;
        }

        if(!repo.isExist()){
            System.out.println("No taxi is available at this moment");
            return;
        }

        Taxi selectedTaxi = null;

        int selectedTaxiDistance = Integer.MAX_VALUE;

        for(Taxi taxi: repo.getAllTaxis()){
            if(!repo.isAvailable(taxi, LocalDateTime.now())) continue;
            int taxiDistance = Math.abs(taxi.getCurrentLocation()-pickup);

            if(taxiDistance == selectedTaxiDistance){
                    if(taxi.getEarnings()<selectedTaxi.getEarnings()){
                        selectedTaxi = taxi;
                        selectedTaxiDistance = taxiDistance;
                    }
                }
            
            else if(taxiDistance < selectedTaxiDistance){
                selectedTaxi = taxi;
                selectedTaxiDistance = taxiDistance;
            }

        }

        if(selectedTaxi == null){
            System.out.println("No taxi is available at this moment");
            return;
        }

        Booking booking = new Booking(selectedTaxi.getId(), pickup, drop, calculateFare(pickup, drop));
        repo.bookTaxi(selectedTaxi, booking);
        repo.getBooking(booking);
        
    }

    public void displayAllBookings(){
        repo.getAllBookings();
    }

    public int calculateFare(char pickup, char drop){
        int distance = Math.abs(pickup-drop)*5;
        
        if(distance<=5){
            return 100;
        }
        else{
            int fare = 100+((distance-5)*15);
            return fare;
        }
    }

}
