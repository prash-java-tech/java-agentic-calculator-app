package com.example.agents.agents;

import com.example.agents.model.AgentRequest;
import com.example.agents.model.AgentResponse;

public class ComparisionAgent implements Agent {
    @Override
    public AgentResponse execute(AgentRequest request) {
        double num1 = request.getNumber1();
        double num2 = request.getNumber2();
        String result;
        if (num1 > num2) {
            result = num1 + " is greater than " + num2;
        } else if (num1 < num2) {
            result = num1 + " is less than " + num2;
        } else {
            result = num1 + " is equal to " + num2;
        }
        return new AgentResponse(result);
    }
    
}
