package Exercise_8;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> customers = Arrays.asList("tan wei jun", "   ", "jing zhen", "wong qi jie", "tan eu chin");
        
        List<String> checkTans = customers.stream()
                .filter(c -> c.startsWith("tan") && !c.trim().isEmpty())
                .map(c -> c.toUpperCase())
                .collect(Collectors.toList());
        
        System.out.println(checkTans);
    } 
}
