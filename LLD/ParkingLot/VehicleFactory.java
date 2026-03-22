public class VehicleFactory {

    public static Vehicle createVehicle(String licensePlate, VehicleType vehicleType) {
        if(vehicleType == VehicleType.BIKE) {
            return new Bike(licensePlate);
        } else if(vehicleType == VehicleType.CAR) {
            return new Car(licensePlate);
        } else if(vehicleType == VehicleType.TRUCK) {
            return new Truck(licensePlate);
        }
        throw new IllegalArgumentException("Invalid vehicle type");
    }
}