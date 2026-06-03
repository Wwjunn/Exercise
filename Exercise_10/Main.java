package Exercise_10;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, String> flightMap = new HashMap<>();
        flightMap.put("MH320", "Kuala Lumpur to Beijing");
        flightMap.put("AK512", "Johor Bahru to Penang");
        flightMap.put("AK512", "Johor Bahru to Bangkok");
        
        System.out.println(flightMap.get("AK512"));
    }
}
