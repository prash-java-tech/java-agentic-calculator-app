package com.example.agents.agents;

import com.example.agents.model.AgentRequest;
import com.example.agents.model.AgentResponse;

public interface Agent {
    AgentResponse execute(AgentRequest request);
}
