public class VehicleDemo {
    public static void main(String[] args) {

        AbstractVehicle[] vehicles = {
                new Car(),
                new Motorcycle(),
                new Bus(),
                new ElectricCar(),
                new ElectricMotorcycle()
        };

        System.out.println("Vehicle Demonstration\n");

        for (AbstractVehicle vehicle : vehicles) {
            vehicle.start();
            vehicle.stop();
            System.out.println(vehicle.getInfo());
            vehicle.charge();

            if (vehicle.getFuel().equals("Electricity")) {
                System.out.println("Fuel efficiency: "
                        + vehicle.calculateFuelEfficiency() + " kWh/km");
            } else {
                System.out.println("Fuel efficiency: "
                        + vehicle.calculateFuelEfficiency() + " L/km");
            }

            System.out.println();
        }
    }
}