package Exercise_9;

public class Main {
    public static void main(String[] args) {
        PlaneTicketSystem system = new PlaneTicketSystem();
        
        try {
            system.buyTickets(3); 
            System.out.println("If an explosion occurs, this line of code will absolutely not be executed.");
        } catch (SeatNotEnoughException e) {
            System.err.println(e.getMessage());
        }

        System.out.println("[Secure Logout] The ticket-grabbing anomaly has been perfectly resolved, and the entire ticketing system is still running stably.");
    }
}
