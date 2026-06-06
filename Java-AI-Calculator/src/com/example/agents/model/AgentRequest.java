package com.example.agents.model;

import com.example.agents.enums.OperationType;

public class AgentRequest {
    private double number1;
    private double number2;
    private OperationType operation;

    public AgentRequest(double number1, double number2, OperationType operation) {
        this.number1 = number1;
        this.number2 = number2;
        this.operation = operation;
    }

    public double getNumber1() {
        return number1;
    }

    public double getNumber2() {
        return number2;
    }

    public OperationType getOperation() {
        return operation;
    }
    
}
