public class Main {
    public static void main(String[] args) {
        EventManager manager = new EventManager();

        Event event1 = new Event("E001", "Afrobeats Night", "Accra Sports Stadium", 150.0, 100);
        Event event2 = new Event("E002", "Tech Summit", "Kempinski Hotel", 300.0, 50);
        Event event3 = new Event("E003", "Comedy Show", "National Theatre", 80.0, 10);

        manager.addEvent(event1);
        manager.addEvent(event2);
        manager.addEvent(event3);

        System.out.println("\n--- All Events ---");
        manager.displayEvents();

        System.out.println("\n--- Booking Tickets ---");
        manager.bookEventTickets("E001", 25);
        manager.bookEventTickets("E002", 10);
        manager.bookEventTickets("E003", 4);

        System.out.println("\n--- Booking All Remaining Comedy Show Tickets ---");
        manager.bookEventTickets("E003", 6);
        System.out.println("Comedy Show tickets left: " + event3.getAvailableTickets());

        System.out.println("\n--- Trying To Book More Than Available ---");
        manager.bookEventTickets("E003", 2);
        manager.bookEventTickets("E002", 100);

        System.out.println("\n--- Cancelling Tickets ---");
        manager.cancelEventTickets("E001", 5);

        System.out.println("\n--- Trying To Cancel More Than Sold ---");
        manager.cancelEventTickets("E002", 20);

        System.out.println("\n--- Events With Tickets Available ---");
        manager.displayAvailableEvents();

        System.out.println("\n--- Total Revenue ---");
        System.out.println("Total revenue: " + manager.calculateTotalRevenue());
    }
}