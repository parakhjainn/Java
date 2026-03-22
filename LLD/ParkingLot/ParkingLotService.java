public class ParkingLotService {
    public static void main(String[] args) {
        ParkingLot parkingLotInstance = ParkingLot.getInstance();

        parkingLotInstance.addParkingLevel(new ParkingLevel(0, 1));

        // naive way
        Vehicle car = new Car("car-1");
        Vehicle bike = new Bike("bike-1");

        // good way
        Vehicle goodCar = VehicleFactory.createVehicle("car-2", VehicleType.CAR);
        Vehicle goodBike = VehicleFactory.createVehicle("bike-2", VehicleType.BIKE);

        // park vehicle
        parkingLotInstance.parkVehicle(goodCar);
        parkingLotInstance.parkVehicle(goodBike);

        parkingLotInstance.parkVehicle(car); // will fail

        parkingLotInstance.displayAvailability();

        parkingLotInstance.unparkVehicle(goodCar);

        parkingLotInstance.displayAvailability();

        parkingLotInstance.parkVehicle(car);

        /* Output :-
                Vehicle parked successfully
                Vehicle parked successfully
                No spots available
                No spots available
                Parking spot : 1 is occupied by vehicle : bike-2
                Parking spot : 1 is occupied by vehicle : car-2
                Parking spot : 1 is available for type : TRUCK
                Vehicle unparked successfully
                Parking spot : 1 is occupied by vehicle : bike-2
                Parking spot : 1 is available for type : CAR
                Parking spot : 1 is available for type : TRUCK
                Vehicle parked successfully
         */
    }
}