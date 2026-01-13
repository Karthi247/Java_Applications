import java.util.*;

public class ReservationManager {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Bus> buses = new ArrayList<>();
    static ArrayList <Reservation> reservations = new ArrayList<>();
    public static void main(String[] args) {
        

        buses.add(new Bus(1, true, 2, "Chennai - Bangalore"));
        buses.add(new Bus(2, false, 3, "Madurai - Chennai"));
        buses.add(new Bus(3, true, 1, "Coimbatore - Hyderabad"));


        int choice;

        do{
            System.out.println("\n=== BUS RESERVATION SYSTEM ===");
            System.out.println("1. Show Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. Show Reservations");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ShowBuses();
                    break;
                case 2:
                    BookTicket();
                    break;
                case 3:
                    ShowReservation();
                    break;        
                case 4:
                    CancelReservation();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }


        }while(choice!=5);
    }


    public static void ShowBuses(){
        System.out.println("\n Available Buses ");
        for(Bus b:buses){
            b.BusInfo();
        }
    }

    public static void BookTicket(){
        System.out.println("\n Enter Pasanger Name :");
        String Name = sc.next();

        System.out.println("\n Enter Bus No :");
        int BusNo = sc.nextInt();

        for (Bus b : buses){
            if(b.getBusno()==BusNo){
                if(ReservationCount(BusNo) < b.getCapacity()){
                    reservations.add(new Reservation(Name, BusNo));
                    System.out.println("\n Bus is Booked");
                }
                else{
                    System.out.println("\n There is no more Capacity in the bus Book Another Bus ");
                }
                return;
            }
            else{
                System.out.println("Enter valid Bus Number");
            }
        }
    }

    public static int ReservationCount(int BusNo){
        int count=0;
        for (Reservation r:reservations){
            if (r.getBusno()== BusNo){
                count++;
            }
        }return count;
    }

    public static void ShowReservation(){
        System.out.println("\n Current Reservations");
        for (Reservation r:reservations){
            r.DisplayReservation();
        }
    }

    public static void CancelReservation(){
        System.out.println("\n Enter name for Canelation :");
        String Name=sc.next();

        for (int i=0;i<reservations.size();i++){
            if(reservations.get(i).getName().equalsIgnoreCase(Name)){
                reservations.remove(i);
                System.out.println("\n cancelled!");
                return;
            }
            else{
                System.out.println("\n There is no Reservation of the Name: "+Name);
            }
        }
    }

}
