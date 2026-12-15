public class Bus extends AbstractVehicle {

    public Bus() {
        super("Bus", "Diesel");
        fuelEfficiency = 0.25;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nCapacity: 40 passengers";
    }

    public String getType() {
        return type;
    }

    public String getFuel() {
        return fuel;
    }
}