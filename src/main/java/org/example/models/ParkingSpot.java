package org.example.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSpot extends BaseModel {
    private int spotNumber;
    private ParkingSpotStatus status;
    private VehicleType vehicleType;
    private ParkingFloor parkingFloor;
}
