public class Motorcycle extends AbstractVehicle {

    public Motorcycle() {
        super("Motorcycle", "Gasoline");
        fuelEfficiency = 0.04;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nColor: Black";
    }
}