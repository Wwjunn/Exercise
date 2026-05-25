package Exercise_2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] garage = {"Honda", "Porsche", "Tesla"};
        
        try{
            System.out.println("Enter which one are you want to check");
            int number = input.nextInt();
            System.out.println(garage[number - 1]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Error: Enter the car is on the list");
        }
        catch (InputMismatchException e) {
            System.out.println("Error: You must enter a valid integer (number)!");
        }
        finally{
            input.close();
        }
    }
}
