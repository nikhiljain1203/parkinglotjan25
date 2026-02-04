package org.example.controllers;

import org.example.models.DTOs.TicketRequestObject;
import org.example.models.DTOs.TicketResponseObject;
import org.example.models.Ticket;

public class TicketController {
    TicketResponseObject issueTicket(TicketRequestObject ticketRequest) {
        // Implementation for issuing a parking ticket
        Ticket ticket = TicketService.createTicket(ticketRequest);
        return mapToResponseObject(ticket);
    }

    private TicketResponseObject mapToResponseObject(Ticket ticket) {
        TicketResponseObject response = new TicketResponseObject();
        response.setTicketNumber(ticket.getTicketNumber());
        response.setEntryTime(ticket.getEntryTime());
        response.setVehicle(ticket.getVehicle());
        return response;
    }
}
