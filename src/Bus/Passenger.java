package Bus;


public class Passenger {

    private String passengerName;
    private int age;
    private String journeyDate;
    private String fromCity;
    private String toCity;
    private double distance;
    private double totalBill;

    // Constructor
    public Passenger(String passengerName, int age,
            String journeyDate, String fromCity,
            String toCity, double distance) {

        this.passengerName = passengerName;
        this.age = age;
        this.journeyDate = journeyDate;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.distance = distance;

        this.totalBill = distance * 2;
    }

    // Display Ticket
    public void displayTicket() {

        System.out.println("\n==================================");
        System.out.println("       BUS RESERVATION TICKET");
        System.out.println("==================================");

        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Passenger Age  : " + age);
        System.out.println("Journey Date   : " + journeyDate);

        System.out.println("----------------------------------");

        System.out.println("From City      : " + fromCity);
        System.out.println("To City        : " + toCity);

        System.out.println("Distance       : " + distance + " KM");
        System.out.println("Price Per KM   : Rs.2");

        System.out.println("----------------------------------");

        System.out.println("Total Bill     : Rs." + totalBill);

        System.out.println("==================================");
        System.out.println("       BOOKING SUCCESSFUL!");
        System.out.println("==================================");
    }
}