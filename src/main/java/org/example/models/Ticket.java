package org.example.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Ticket extends BaseModel {
    private int ticketNumber;
    private Date entryTime;
    private Vehicle vehicle;
    private Gate generatedAtGate;
    private Operator generatedBy;
    private ParkingSpot assignedParkingSpot;
}
