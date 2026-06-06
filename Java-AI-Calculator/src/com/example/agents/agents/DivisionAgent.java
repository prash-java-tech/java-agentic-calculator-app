package com.example.agents.agents;

import com.example.agents.model.AgentRequest;
import com.example.agents.model.AgentResponse;

public class DivisionAgent implements Agent {
    @Override
    public AgentResponse execute(AgentRequest request) {
        if (request.getNumber2() == 0) {
            return new AgentResponse("Error: Division by zero");
        }
        double result = request.getNumber1() / request.getNumber2();
        return new AgentResponse(String.valueOf(result));
    }
    
}
