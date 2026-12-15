public class ElectricMotorcycle extends AbstractVehicle {

    public ElectricMotorcycle() {
        super("Electric Motorcycle", "Electricity");
        fuelEfficiency = 0.05;
    }

    @Override
    public void charge() {
        System.out.println("Electric motorcycle is charging...");
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nColor: Blue";
    }
}