
import java.time.*;
import java.util.*;

abstract class Event {
    private String name;
    private LocalDate date;
    private String slot;
    private String venue;
    private double rating;
    private double ticketPrice;
    private List<Integer> bookedSeats = new ArrayList<>();

    public Event(String name, LocalDate date, String slot,
                 String venue, double rating, double ticketPrice) {
        this.name = name;
        this.date = date;
        this.slot = slot;
        this.venue = venue;
        this.rating = rating;
        this.ticketPrice = ticketPrice;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getAvailableSeats() {
        return 100 - bookedSeats.size();
    }

    // Book consecutive seats together
    public List<Integer> bookSeats(int count) {
        if (count <= 0 || count > getAvailableSeats()) {
            return Collections.emptyList();
        }

        for (int start = 1; start <= 100 - count + 1; start++) {
            boolean available = true;

            for (int seat = start; seat < start + count; seat++) {
                if (bookedSeats.contains(seat)) {
                    available = false;
                    break;
                }
            }

            if (available) {
                List<Integer> selected = new ArrayList<>();

                for (int seat = start; seat < start + count; seat++) {
                    bookedSeats.add(seat);
                    selected.add(seat);
                }

                return selected;
            }
        }

        return Collections.emptyList();
    }
}

class Movie extends Event {
    public Movie(String name, LocalDate date, String slot,
                 String venue, double rating, double price) {
        super(name, date, slot, venue, rating, price);
    }
}

class ComedyShow extends Event {
    public ComedyShow(String name, LocalDate date, String slot,
                      String venue, double rating, double price) {
        super(name, date, slot, venue, rating, price);
    }
}

class Booking {
    private static int nextId = 1;
    private int bookingId;
    private Event event;
    private List<Integer> seats;
    private LocalDate bookingDate;
    private double amount;

    public Booking(Event event, List<Integer> seats) {
        this.bookingId = nextId++;
        this.event = event;
        this.seats = new ArrayList<>(seats);
        this.bookingDate = LocalDate.now();
        this.amount = seats.size() * event.getTicketPrice();
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void display() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Event: " + event.getName());
        System.out.println("Seats: " + seats);
        System.out.println("Amount: Rs. " + amount);
    }
}

class User {
    private String name;
    private List<Booking> bookings = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public Booking book(Event event, int count) {
        List<Integer> seats = event.bookSeats(count);

        if (seats.isEmpty()) {
            System.out.println("Booking failed: seats unavailable.");
            return null;
        }

        Booking booking = new Booking(event, seats);
        bookings.add(booking);
        booking.display();
        return booking;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}

class Admin {
    public void weeklySales(List<Booking> bookings) {
        LocalDate today = LocalDate.now();
        LocalDate start = today.minusDays(6);
        double total = 0;

        for (Booking booking : bookings) {
            LocalDate date = booking.getBookingDate();

            if (!date.isBefore(start) && !date.isAfter(today)) {
                total += booking.getAmount();
            }
        }

        System.out.println("Weekly sales: Rs. " + total);
    }
}

public class Main {
    public static void main(String[] args) {
        Event movie = new Movie(
            "Interstellar",
            LocalDate.now().plusDays(2),
            "6 PM",
            "Screen 1",
            9.0,
            250
        );

        User rama = new User("Rama");
        User shanta = new User("Shanta");

        List<Booking> allBookings = new ArrayList<>();

        // Rama books two tickets.
        Booking b1 = rama.book(movie, 2);
        if (b1 != null) allBookings.add(b1);

        // Shanta tries to book the same event.
        Booking b2 = shanta.book(movie, 99);
        if (b2 != null) allBookings.add(b2);

        // Admin checks sales.
        Admin admin = new Admin();
        admin.weeklySales(allBookings);
    }
}
