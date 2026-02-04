package org.example.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Payment extends BaseModel{
    private PaymentMode paymentMode;
    private Double amount;
    private Date time;
    private PaymentStatus status;
    private String referenceNumber;
}
