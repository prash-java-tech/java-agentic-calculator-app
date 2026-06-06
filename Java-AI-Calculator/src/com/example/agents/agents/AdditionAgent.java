package com.example.agents.agents;

import com.example.agents.model.AgentRequest;
import com.example.agents.model.AgentResponse;

public class AdditionAgent implements Agent {
        @Override
        public AgentResponse execute(AgentRequest request) {
            double result = request.getNumber1() + request.getNumber2();
            return new AgentResponse(String.valueOf(result));
        }
}
