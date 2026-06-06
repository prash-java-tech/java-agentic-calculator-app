package com.example.agents;

import java.util.Scanner;

import com.example.agents.root.RootAgent;
import com.example.agents.model.AgentRequest;
import com.example.agents.model.AgentResponse;
import com.example.agents.enums.OperationType;

public class Main {
    public static void main(String[] args) {
        System.out.println("AI Calculator Agents");
        RootAgent rootAgent = new RootAgent();
        System.out.println("Enter first operand: ");
        Scanner scanner = new Scanner(System.in);
        double number1 = scanner.nextDouble();
        System.out.println("Enter second operand: ");
        double number2 = scanner.nextDouble();
        System.out.println("""

                Select Operation:

                1.ADD

                2.SUBTRACT

                3.MULTIPLY

                4.DIVIDE

                5.MODULO

                6.COMPARE

                """);
        int choice = scanner.nextInt();
        OperationType operationType = switch (choice) {
            case 1 -> OperationType.ADD;
            case 2 -> OperationType.SUBTRACT;
            case 3 -> OperationType.MULTIPLY;
            case 4 -> OperationType.DIVIDE;
            case 5 -> OperationType.MODULO;
            case 6 -> OperationType.COMPARE;
            default -> null;
        };
        scanner.close();
        if (operationType == null) {
            System.out.println("Invalid choice. Exiting.");
            return;
        }
        AgentRequest request = new AgentRequest(number1, number2, operationType);
        AgentResponse response = rootAgent.orchestrate(request);
        System.out.println("Final Result: " + response.getResult());

    }
}
