import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketBooking booking = new TicketBooking();
        TicketCancellation cancellation = new TicketCancellation();
        PassengerRecords records = new PassengerRecords();

        while (true) {
            System.out.println("\n=== Ticket Reservation System ===");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. View Passenger Records");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Gender: ");
                    sc.nextLine();
                    String gender = sc.nextLine();
                    System.out.print("Enter Seat Number: ");
                    int seatNumber = sc.nextInt();

                    Passenger p = new Passenger(name, age, gender, seatNumber);
                    booking.bookTicket(p);
                    break;

                case 2:
                    System.out.print("Enter Seat Number to Cancel: ");
                    int seatToCancel = sc.nextInt();
                    cancellation.cancelTicket(seatToCancel);
                    break;

                case 3:
                    records.displayPassengers();
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
