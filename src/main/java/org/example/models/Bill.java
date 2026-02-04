package org.example.models;

import java.util.Date;
import java.util.List;

public class Bill extends BaseModel {
    private Date exitTime;
    private double amount;
    private Ticket ticket;
    private Operator generatedBy;
    private Gate exitAtGate;
    private BillStatus status;
    private List<Payment> payments;
}
