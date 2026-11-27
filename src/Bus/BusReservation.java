package Bus;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BusReservation {

    Scanner sc;

    // Login Credentials
    private String username = "vishwa";
    private String password = "0312";

    private final double PRICE_PER_KM = 2;

    // Constructor
    public BusReservation(Scanner sc) {
        this.sc = sc;
    }

    // 20 Indian Cities
    String[] cities = {

        "Delhi",
        "Mumbai",
        "Kolkata",
        "Chennai",
        "Bengaluru",
        "Hyderabad",
        "Pune",
        "Ahmedabad",
        "Jaipur",
        "Lucknow",
        "Bhopal",
        "Indore",
        "Surat",
        "Nagpur",
        "Visakhapatnam",
        "Vijayawada",
        "Kochi",
        "Thiruvananthapuram",
        "Bhubaneswar",
        "Patna"
    };

    // Latitude
    double[] latitude = {

        28.61, 19.07, 22.57, 13.08, 12.97,
        17.38, 18.52, 23.02, 26.91, 26.85,
        23.25, 22.72, 21.17, 21.15, 17.68,
        16.51, 9.93, 8.52, 20.30, 25.59
    };

    // Longitude
    double[] longitude = {

        77.20, 72.87, 88.36, 80.27, 77.59,
        78.48, 73.85, 72.57, 75.78, 80.94,
        77.41, 75.86, 72.83, 79.08, 83.22,
        80.63, 76.27, 76.94, 85.82, 85.14
    };


    // 1. LOGIN METHOD
    public boolean login() {

        System.out.println("\n================================");
        System.out.println("       BUS RESERVATION LOGIN");
        System.out.println("================================");

        System.out.print("Enter Username: ");
        String enteredUsername = sc.nextLine();

        System.out.print("Enter Password: ");
        String enteredPassword = sc.nextLine();

        if (username.equals(enteredUsername)
                && password.equals(enteredPassword)) {

            System.out.println("\nLogin Successful!");

            return true;

        } else {

            System.out.println("\nInvalid Username or Password!");

            return false;
        }
    }


    // 2. DISPLAY CITIES
    public void displayCities() {

        for (int i = 0; i < cities.length; i++) {

            System.out.println((i + 1) + ". " + cities[i]);
        }
    }


    // 3. DISTANCE CALCULATION
    public double calculateDistance(int from, int to) {

        double lat1 = Math.toRadians(latitude[from]);
        double lat2 = Math.toRadians(latitude[to]);

        double lon1 = Math.toRadians(longitude[from]);
        double lon2 = Math.toRadians(longitude[to]);

        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a)
        );

        double earthRadius = 6371;

        double straightDistance = earthRadius * c;

        // Approximate road distance
        double roadDistance = straightDistance * 1.25;

        return Math.round(roadDistance);
    }


    // 4. BOOK TICKET METHOD
    public void bookTicket() {

        try {

            System.out.println("\n================================");
            System.out.println("         TICKET BOOKING");
            System.out.println("================================");

            // Passenger Name
            System.out.print("Enter Passenger Name: ");

            String name = sc.nextLine();

            if (name.trim().isEmpty()) {

                System.out.println("Name Cannot Be Empty!");
                return;
            }


            // Passenger Age
            System.out.print("Enter Passenger Age: ");

            int age = Integer.parseInt(sc.nextLine());

            if (age <= 0 || age > 120) {

                System.out.println("Invalid Age!");
                return;
            }


            // Journey Date
            System.out.print("Enter Journey Date (YYYY-MM-DD): ");

            String date = sc.nextLine();

            LocalDate journeyDate = LocalDate.parse(date);

            if (journeyDate.isBefore(LocalDate.now())) {

                System.out.println("Journey Date Cannot Be In Past!");
                return;
            }


            // FROM CITY SELECTION
            System.out.println("\n================================");
            System.out.println("       SELECT FROM CITY");
            System.out.println("================================");

            displayCities();

            System.out.print("\nSelect From City Number: ");

            int fromChoice = Integer.parseInt(sc.nextLine());

            if (fromChoice < 1 || fromChoice > cities.length) {

                System.out.println("Invalid From City Selection!");
                return;
            }

            int fromIndex = fromChoice - 1;

            System.out.println("\nSelected From City: "
                    + cities[fromIndex]);


            // TO CITY SELECTION
            System.out.println("\n================================");
            System.out.println("        SELECT TO CITY");
            System.out.println("================================");

            displayCities();

            System.out.print("\nSelect To City Number: ");

            int toChoice = Integer.parseInt(sc.nextLine());

            if (toChoice < 1 || toChoice > cities.length) {

                System.out.println("Invalid To City Selection!");
                return;
            }

            int toIndex = toChoice - 1;

            System.out.println("\nSelected To City: "
                    + cities[toIndex]);


            // SAME CITY VALIDATION
            if (fromIndex == toIndex) {

                System.out.println(
                        "From and To Cities Cannot Be Same!"
                );

                return;
            }


            // DISTANCE CALCULATION
            double distance = calculateDistance(
                    fromIndex, toIndex
            );


            // CREATE PASSENGER OBJECT
            Passenger passenger = new Passenger(
                    name,
                    age,
                    date,
                    cities[fromIndex],
                    cities[toIndex],
                    distance
            );


            // DISPLAY TICKET
            passenger.displayTicket();

        }

        catch (NumberFormatException e) {

            System.out.println("Please Enter Valid Numbers!");

        }

        catch (DateTimeParseException e) {

            System.out.println("Invalid Date Format!");
            System.out.println("Use YYYY-MM-DD Format.");
        }
    }
}
