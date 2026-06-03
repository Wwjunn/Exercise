package Exercise_9;

public class PlaneTicketSystem {
    private int avaSeats = 2;
    
    public void buyTickets(int bookCount) throws SeatNotEnoughException{
        if(bookCount > avaSeats){
            throw new SeatNotEnoughException("Buy ticket unsucessful");
        }
        
        avaSeats -= bookCount;
        System.out.println("Sucessful");
    }
}
