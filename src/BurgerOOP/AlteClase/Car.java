package BurgerOOP.AlteClase;

public class Car {
    private String description;

    public Car(String description){
        this.description = description;
    }

    public void startEngine(){
        System.out.println(getClass().getSimpleName() + " Started it's engine");
    }
    public void drive(){
        runEngine();
        System.out.println(getClass().getSimpleName() + " is driving");
    }
    protected void runEngine(){
        System.out.println(getClass().getSimpleName() + " is running it's engine");
    }
}
class GasPoweredCar extends Car{
    private double avgKmPerLitre;
    private int cylinders;

    public GasPoweredCar(String description){
        super(description);
    }
    public GasPoweredCar(String description, double avgKmPerLitre, int cylinders){
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cylinders = cylinders;
    }

    @Override
    public void startEngine() {
        System.out.printf("Gas -> All %d cylinders are fired up, Ready! \n", cylinders);
    }

    @Override
    protected void runEngine() {
        System.out.printf("Gas -> usage exceeds the average: %.2f \n", avgKmPerLitre);
    }
}

class ElectricCar extends Car{
    private double avgKmPerCharge;
    private int batterySize;

    public ElectricCar(String description, double avgKmPerCharge, int batterySize){
        super(description);
        this.avgKmPerCharge = avgKmPerCharge;
        this.batterySize = batterySize;
    }

    @Override
    public void startEngine() {
       System.out.printf("Electric -> Engine Started, the battery is %d precent\n", batterySize);
    }

    @Override
    protected void runEngine() {
        System.out.printf("Electric -> Engine running, avg consuption is %.2f\n",avgKmPerCharge);
    }
}