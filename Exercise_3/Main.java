package Exercise_3;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashMap<String,Integer> scores = new HashMap<>();
        
        scores.put("Alex", 95);
        scores.put("Benson", 88);
        scores.put("Chris", 92);
        
        System.out.print("Enter student name to check the scores: ");
        String name = input.nextLine();
        
        int stuSco = scores.getOrDefault(name,0);
        
        System.out.println(name + "'s score is " + stuSco);
    }
}
