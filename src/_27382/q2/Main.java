package _27382.q2;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===================== ENTITY ======================
        int id;
        do {
            System.out.print("Enter ID (>0): ");
            id = sc.nextInt();
        } while (id <= 0);

        sc.nextLine(); // clear buffer

        System.out.print("Enter Created Date: ");
        String createdDate = sc.nextLine();

        System.out.print("Enter Updated Date: ");
        String updatedDate = sc.nextLine();

        // ===================== AIRPORT ======================
        System.out.print("Enter Airport Name: ");
        String airportName = sc.nextLine();

        String code;
        while (true) {
            System.out.print("Enter Airport Code (3 uppercase letters): ");
            code = sc.nextLine();
            if (code.matches("[A-Z]{3}")) break;
            System.out.println("Invalid! Must be exactly 3 uppercase letters.");
        }

        System.out.print("Enter Airport Location: ");
        String location = sc.nextLine();

        // ===================== AIRLINE ======================
        System.out.print("Enter Airline Name: ");
        String airlineName = sc.nextLine();

        String airlineCode;
        while (true) {
            System.out.print("Enter Airline Code (2–4 letters): ");
            airlineCode = sc.nextLine();
            if (airlineCode.matches("[A-Za-z]{2,4}")) break;
            System.out.println("Invalid! Must be 2 to 4 letters.");
        }

        String contactEmail;
        while (true) {
            System.out.print("Enter Airline Contact Email: ");
            contactEmail = sc.nextLine();
            if (contactEmail.contains("@")) break;
            System.out.println("Invalid Email. Try again.");
        }

        // ===================== FLIGHT ======================
        System.out.print("Enter Flight Number: ");
        String flightNumber = sc.nextLine();

        System.out.print("Enter Departure: ");
        String departure = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        double baseFare;
        do {
            System.out.print("Enter Base Fare (>0): ");
            baseFare = sc.nextDouble();
        } while (baseFare <= 0);

        sc.nextLine(); // clear buffer

        // ===================== PILOT ======================
        System.out.print("Enter Pilot Name: ");
        String pilotName = sc.nextLine();

        System.out.print("Enter License Number: ");
        String licenseNumber = sc.nextLine();

        int experienceYears;
        do {
            System.out.print("Enter Pilot Experience Years (>=2): ");
            experienceYears = sc.nextInt();
        } while (experienceYears < 2);

        sc.nextLine();

        // ===================== CABIN CREW ======================
        System.out.print("Enter Cabin Crew Name: ");
        String crewName = sc.nextLine();

        System.out.print("Enter Crew Role: ");
        String role = sc.nextLine();

        String shift;
        while (true) {
            System.out.print("Enter Shift (Day/Night): ");
            shift = sc.nextLine();
            if (shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")) break;
            System.out.println("Invalid shift! Enter 'Day' or 'Night'.");
        }

        // ===================== PASSENGER ======================
        System.out.print("Enter Passenger Name: ");
        String passengerName = sc.nextLine();

        int age;
        do {
            System.out.print("Enter Passenger Age (>0): ");
            age = sc.nextInt();
        } while (age <= 0);

        sc.nextLine();

        String gender;
        while (true) {
            System.out.print("Enter Gender (M/F): ");
            gender = sc.nextLine();
            if (gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F")) break;
            System.out.println("Invalid! Enter M or F.");
        }

        String contact;
        while (true) {
            System.out.print("Enter Passenger Contact (10 digits): ");
            contact = sc.nextLine();
            if (contact.matches("\\d{10}")) break;
            System.out.println("Invalid! Must be 10 digits.");
        }

        // ===================== BOOKING ======================
        System.out.print("Enter Booking Date: ");
        String bookingDate = sc.nextLine();

        System.out.print("Enter Seat Number: ");
        String seatNumber = sc.nextLine();

        String travelClass;
        while (true) {
            System.out.print("Enter Travel Class (Economy/Business/First): ");
            travelClass = sc.nextLine();
            if (travelClass.equalsIgnoreCase("Economy") ||
                    travelClass.equalsIgnoreCase("Business") ||
                    travelClass.equalsIgnoreCase("First")) break;
            System.out.println("Invalid class! Try again.");
        }

        // ===================== PAYMENT ======================
        System.out.print("Enter Payment Date: ");
        String paymentDate = sc.nextLine();

        System.out.print("Enter Payment Method: ");
        String paymentMethod = sc.nextLine();

        double amountPaid;
        do {
            System.out.print("Enter Amount Paid (>0): ");
            amountPaid = sc.nextDouble();
        } while (amountPaid <= 0);

        sc.nextLine();

        // ===================== TICKET ======================
        System.out.print("Enter Ticket Number: ");
        String ticketNumber = sc.nextLine();

        System.out.print("Enter Issue Date: ");
        String issueDate = sc.nextLine();

        Ticket ticket = new Ticket(
                id, createdDate, updatedDate,
                airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid,
                ticketNumber, issueDate
        );

        // ===================== DISPLAY ALL VALUES ======================
        System.out.println("\n===============================");
        System.out.println("   FLIGHT BOOKING SUMMARY");
        System.out.println("===============================\n");

        System.out.println("ID: " + ticket.getId());
        System.out.println("Created Date: " + ticket.getCreatedDate());
        System.out.println("Updated Date: " + ticket.getUpdatedDate());
        System.out.println("Airport Name: " + ticket.getAirportName());
        System.out.println("Airport Code: " + ticket.getCode());
        System.out.println("Location: " + ticket.getLocation());
        System.out.println("Airline: " + ticket.getAirlineName());
        System.out.println("Airline Code: " + ticket.getAirlineCode());
        System.out.println("Airline Email: " + ticket.getContactEmail());
        System.out.println("Flight Number: " + ticket.getFlightNumber());
        System.out.println("Departure: " + ticket.getDeparture());
        System.out.println("Destination: " + ticket.getDestination());
        System.out.println("Base Fare: " + ticket.getBaseFare());
        System.out.println("Pilot Name: " + ticket.getPilotName());
        System.out.println("License Number: " + ticket.getLicenseNumber());
        System.out.println("Experience: " + ticket.getExperienceYears());
        System.out.println("Crew Name: " + ticket.getCrewName());
        System.out.println("Crew Role: " + ticket.getRole());
        System.out.println("Shift: " + ticket.getShift());
        System.out.println("Passenger Name: " + ticket.getPassengerName());
        System.out.println("Age: " + ticket.getAge());
        System.out.println("Gender: " + ticket.getGender());
        System.out.println("Passenger Contact: " + ticket.getContact());
        System.out.println("Booking Date: " + ticket.getBookingDate());
        System.out.println("Seat Number: " + ticket.getSeatNumber());
        System.out.println("Travel Class: " + ticket.getTravelClass());
        System.out.println("Payment Date: " + ticket.getPaymentDate());
        System.out.println("Payment Method: " + ticket.getPaymentMethod());
        System.out.println("Amount Paid: " + ticket.getAmountPaid());
        System.out.println("Ticket Number: " + ticket.getTicketNumber());
        System.out.println("Issue Date: " + ticket.getIssueDate());

        System.out.println("\nFare Calculated: " + ticket.calculateFare());
        System.out.println(" END ");
        System.out.println("\n ID: 27382 ");





}
    }