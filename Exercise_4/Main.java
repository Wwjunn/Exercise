package Exercise_4;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> boxes = new ArrayList<>();
        boxes.add(2);
        boxes.add(7);
        boxes.add(11);
        boxes.add(15);
        int target = 9;
        
        HashMap<Integer, Boolean> map = new HashMap<>();
        
        for(int num : boxes){
            int comp = target - num;
            
            if(map.containsKey(comp) == true){
                System.out.println("The two number is " + num + " and " + comp);
                break;
            }
            else{
                map.put(num, true);
            }
        }
    }
}
