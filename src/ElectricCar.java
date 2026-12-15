public class ElectricCar extends AbstractVehicle {

    public ElectricCar() {
        super("Electric Car", "Electricity");
        fuelEfficiency = 0.18;
    }

    @Override
    public void charge() {
        System.out.println("Electric car is charging...");
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nColor: White";
    }
}