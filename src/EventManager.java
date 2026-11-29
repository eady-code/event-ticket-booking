import java.util.ArrayList;

public class EventManager {
    private ArrayList<Event> events;

    public EventManager() {
        events = new ArrayList<Event>();
    }

    public void addEvent(Event event) {
        if (event == null || event.getEventId() == null) {
            System.out.println("Invalid event");
            return;
        }
        if (event.getTicketPrice() <= 0 || event.getTotalTickets() <= 0) {
            System.out
                    .println("Cannot add " + event.getEventName() + " because the price or total tickets is not valid");
            return;
        }
        if (findEvent(event.getEventId()) != null) {
            System.out.println("Event with ID " + event.getEventId() + " already exists");
        } else {
            events.add(event);
            System.out.println("Event added: " + event.getEventName());
        }
    }

    public Event findEvent(String eventId) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getEventId().equals(eventId)) {
                return events.get(i);
            }
        }
        return null;
    }

    public void bookEventTickets(String eventId, int quantity) {
        Event event = findEvent(eventId);
        if (event == null) {
            System.out.println("Event not found");
        } else {
            event.bookTickets(quantity);
        }
    }

    public void cancelEventTickets(String eventId, int quantity) {
        Event event = findEvent(eventId);
        if (event == null) {
            System.out.println("Event not found");
        } else {
            event.cancelTickets(quantity);
        }
    }

    public void displayEvents() {
        for (int i = 0; i < events.size(); i++) {
            System.out.println(events.get(i));
        }
    }

    public void displayAvailableEvents() {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getAvailableTickets() > 0) {
                System.out.println(events.get(i));
            }
        }
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (int i = 0; i < events.size(); i++) {
            total = total + events.get(i).calculateRevenue();
        }
        return total;
    }
}