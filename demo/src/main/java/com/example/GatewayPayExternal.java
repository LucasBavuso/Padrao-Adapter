package com.example;

public class GatewayPayExternal {
    public void executeTransaction(double amountInCents) {
        System.out.println("[PayExternal] Transação de " + amountInCents + " centavos executada.");
    }
}