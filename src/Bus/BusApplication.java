package Bus;


import java.util.Scanner;

public class BusApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create BusReservation Object
        BusReservation bus = new BusReservation(sc);

        // USER LOGIN
        boolean status = bus.login();

        if (status) {

            int choice;

            do {

                System.out.println("\n================================");
                System.out.println("     BUS RESERVATION SYSTEM");
                System.out.println("================================");

                System.out.println("1. Book Bus Ticket");
                System.out.println("2. Exit");

                System.out.print("\nEnter Your Choice: ");

                try {

                    choice = Integer.parseInt(sc.nextLine());

                    switch (choice) {

                        case 1:

                            bus.bookTicket();
                            break;

                        case 2:

                            System.out.println("\nThank You!");

                            System.out.println(
                                    "Have a Safe Journey!"
                            );

                            break;

                        default:

                            System.out.println("Invalid Choice!");
                    }

                }

                catch (NumberFormatException e) {

                    System.out.println("Please Enter Valid Choice!");

                    choice = 0;
                }

            } while (choice != 2);

        }

        sc.close();
    }
}