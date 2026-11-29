public class Event {
    private String eventId;
    private String eventName;
    private String venue;
    private double ticketPrice;
    private int totalTickets;
    private int ticketsSold;

    public Event(String eventId, String eventName, String venue, double ticketPrice, int totalTickets) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.venue = venue;
        this.ticketsSold = 0;
        setTicketPrice(ticketPrice);
        setTotalTickets(totalTickets);
    }

    public String getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getVenue() {
        return venue;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getTicketsSold() {
        return ticketsSold;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice > 0) {
            this.ticketPrice = ticketPrice;
        } else {
            System.out.println("Ticket price must be greater than 0");
        }
    }

    public void setTotalTickets(int totalTickets) {
        if (totalTickets <= 0) {
            System.out.println("Total tickets must be greater than 0");
        } else if (totalTickets < ticketsSold) {
            System.out.println("Total tickets cannot be less than tickets already sold");
        } else {
            this.totalTickets = totalTickets;
        }
    }

    public boolean bookTickets(int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0");
            return false;
        }
        if (quantity > getAvailableTickets()) {
            System.out.println("Not enough tickets for " + eventName + ". Only " + getAvailableTickets() + " left");
            return false;
        }
        ticketsSold = ticketsSold + quantity;
        System.out.println(quantity + " tickets booked for " + eventName);
        return true;
    }

    public boolean cancelTickets(int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0");
            return false;
        }
        if (quantity > ticketsSold) {
            System.out.println("Cannot cancel " + quantity + " tickets for " + eventName + ". Only " + ticketsSold + " sold");
            return false;
        }
        ticketsSold = ticketsSold - quantity;
        System.out.println(quantity + " tickets cancelled for " + eventName);
        return true;
    }

    public int getAvailableTickets() {
        return totalTickets - ticketsSold;
    }

    public double calculateRevenue() {
        return ticketsSold * ticketPrice;
    }

    @Override
    public String toString() {
        return "Event ID: " + eventId + ", Name: " + eventName + ", Venue: " + venue
                + ", Price: " + ticketPrice + ", Total: " + totalTickets
                + ", Sold: " + ticketsSold + ", Available: " + getAvailableTickets();
    }
}