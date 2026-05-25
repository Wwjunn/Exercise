package Exercise_1;

public class ElectricCar extends Car {
    private int batteryCapacity;
    
    public ElectricCar(String brand, int batteryCapacity){
	super(brand);
	this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void run(){
        System.out.println("The electric car is running silently on the road");
    }
}
