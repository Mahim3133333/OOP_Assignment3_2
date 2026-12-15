public class Car extends AbstractVehicle {

    public Car() {
        super("Car", "Petrol");
        fuelEfficiency = 0.07;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nColor: Red";
    }
}