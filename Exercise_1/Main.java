package Exercise_1;

public class Main {
    public static void main(String[] args) {
        Car[] taxiFleet = new Car[2];
        
        taxiFleet[0] = new Car("Honda");
        taxiFleet[1] = new ElectricCar("Porsche", 90);
        
        for (int i = 0; i < taxiFleet.length; i++) {
            taxiFleet[i].run(); 
        }
    }
}
