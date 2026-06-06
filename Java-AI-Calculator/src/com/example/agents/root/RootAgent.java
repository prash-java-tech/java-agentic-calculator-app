package com.example.agents.root;

import java.util.Map;

import com.example.agents.agents.AdditionAgent;
import com.example.agents.agents.Agent;
import com.example.agents.agents.ComparisionAgent;
import com.example.agents.agents.DivisionAgent;
import com.example.agents.agents.ModuloAgent;
import com.example.agents.agents.MultiplicationAgent;
import com.example.agents.agents.SubstractionAgent;
import com.example.agents.enums.OperationType;
import com.example.agents.model.AgentRequest;
import com.example.agents.model.AgentResponse;

public class RootAgent {
    private final Map<OperationType, Agent> registry;

    public RootAgent() {
        registry = Map.of(
            OperationType.ADD, new AdditionAgent(),
            OperationType.SUBTRACT, new SubstractionAgent(),
            OperationType.MULTIPLY, new MultiplicationAgent(),
            OperationType.DIVIDE, new DivisionAgent(),
            OperationType.MODULO, new ModuloAgent(),
            OperationType.COMPARE, new ComparisionAgent()
        );
    }

    public AgentResponse orchestrate(AgentRequest request) {
        Agent agent = registry.get(request.getOperation());
        if (agent == null) {
            return new AgentResponse("Unsupported operation: " + request.getOperation());
    }
        System.out.println("RootAgent: Delegating request to ->  " + agent.getClass().getSimpleName());
        AgentResponse response = agent.execute(request);
        System.out.println("RootAgent: Received response from ->  " + agent.getClass().getSimpleName() + " with result: " + response.getResult());
        return response;
    }
}
