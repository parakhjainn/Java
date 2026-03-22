import java.util.*;

public class ParkingLot {
    private static ParkingLot instance;
    private List<ParkingLevel> levelList;

    private ParkingLot() {
        levelList = new ArrayList<>();
    }

    public static synchronized ParkingLot getInstance() {
        if(instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addParkingLevel(ParkingLevel parkingLevel) {
        levelList.add(parkingLevel);
    }

    public boolean parkVehicle(Vehicle vehicle) {
        for(ParkingLevel level : levelList) {
            if(level.parkVehicle(vehicle)) {
                System.out.println("Vehicle parked successfully");
                return true;
            }
        }
        System.out.println("No spots available");
        return false;
    }

    public boolean unparkVehicle(Vehicle vehicle) {
        for(ParkingLevel level : levelList) {
            if(level.unparkVehicle(vehicle)) {
                System.out.println("Vehicle unparked successfully");
                return true;
            }
        }
        return false;
    }

    public void displayAvailability() {
        for(ParkingLevel level : levelList) {
            level.displayAvailability();
        }
    }
}