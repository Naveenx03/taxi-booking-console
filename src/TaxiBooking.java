import service.TaxiService;
import util.Helper;

import java.util.Scanner;

public class TaxiBooking{
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        TaxiService service = new TaxiService();

        // Assumption: This system supports only real-time bookings.
        // No future or past slot reservations are allowed.

        System.out.println("+-----------------------------------+");
        System.out.println("|        Taxi Booking Portal        |");
        System.out.println("+-----------------------------------+");
        System.out.println();

        while(true){
            Helper.displayOptions();
            System.out.print("Enter your choice: ");
            int choice = in.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter No.Of taxis to add: ");
                    int taxiCount = in.nextInt();
                    service.addTaxi(taxiCount);
                    System.out.println();
                    break;
                
                case 2:
                    Helper.displayLocations();
                    System.out.print("Enter Pickup: ");
                    char pickup = in.next().toUpperCase().charAt(0);
                    System.out.print("Enter Drop: ");
                    char drop = in.next().toUpperCase().charAt(0);
                    service.bookTaxi(pickup, drop);
                    System.out.println();
                    break;

                case 3:
                    service.displayAllBookings();
                    System.out.println();
                    break;
                
                case 4:
                    System.out.println("Exiting........");
                    in.close();
                    return;
            
                default:
                    System.out.println("Invalid choice, Try again.......");
                    System.out.println();
                    break;
            }
        }
    }
}