package org.example.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Gate extends BaseModel {
    private int gateNumber;
    private GateType gateType;
    private Operator operator;
    private GateStatus status;
}
