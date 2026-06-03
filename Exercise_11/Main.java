package Exercise_11;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        double price = 400.00;
        
        System.out.print("Eenter your cabin: ");
        String cabin = in.nextLine();
        
        if(cabin.equalsIgnoreCase("first")){
            price *= 0.9;
        }else if(cabin.equalsIgnoreCase("economy")){
            price *= 0.5;
        }else{
            System.out.println("Error!!!");
        }
        
        System.out.println("Your cabin is " + cabin + " and your price is " + price);
    }
}
