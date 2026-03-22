import java.util.*;

public class ParkingLevel {
    private int floorId;
    private List<ParkingSpot> parkingSpotList;

    public ParkingLevel(int floorId, int numSpots) {
        this.floorId = floorId;
        parkingSpotList = new ArrayList<>();

        // create numSpots for Bike
        for(int i = 0; i < numSpots; i++) {
            parkingSpotList.add(new ParkingSpot(i + 1, VehicleType.BIKE));
        }

        // create numSpots for Car
        for(int i = 0; i < numSpots; i++) {
            parkingSpotList.add(new ParkingSpot(i + 1, VehicleType.CAR));
        }

        // create numSpots for Truck
        for(int i = 0; i < numSpots; i++) {
            parkingSpotList.add(new ParkingSpot(i + 1, VehicleType.TRUCK));
        }
    }

    public synchronized boolean parkVehicle(Vehicle vehicle) {
        for(ParkingSpot parkingSpot : parkingSpotList) {
            try {
                parkingSpot.parkVehicle(vehicle);
                return true;
            } catch (Exception e) {
                //
            }
        }
        System.out.println("No spots available");
        return false;
    }

    public synchronized boolean unparkVehicle(Vehicle vehicle) {
        for(ParkingSpot parkingSpot : parkingSpotList) {
            if(!parkingSpot.isAvailable() && parkingSpot.getParkedVehicle().equals(vehicle)) {
                parkingSpot.unparkVehicle();
                return true;
            }
        }
        return false;
    }

    public void displayAvailability() {
        for(ParkingSpot parkingSpot : parkingSpotList) {
            if(parkingSpot.isAvailable()) {
                System.out.println("Parking spot : " + parkingSpot.getSpotNumber() + " is available for type : "
                        + parkingSpot.getVehicleType());
            } else {
                System.out.println("Parking spot : " + parkingSpot.getSpotNumber() + " is occupied by vehicle : "
                        + parkingSpot.getParkedVehicle().getLicensePlate());
            }
        }
    }
}