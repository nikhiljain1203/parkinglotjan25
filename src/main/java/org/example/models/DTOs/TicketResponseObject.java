package org.example.models.DTOs;

import lombok.Getter;
import lombok.Setter;
import org.example.models.Gate;
import org.example.models.Operator;
import org.example.models.ParkingSpot;
import org.example.models.Vehicle;

import java.util.Date;

@Getter
@Setter
public class TicketResponseObject {
    private int ticketNumber;
    private Date entryTime;
    private Vehicle vehicle;
}
