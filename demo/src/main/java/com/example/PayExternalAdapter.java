package com.example;

public class PayExternalAdapter implements ProcessadorPagamento {
    private final GatewayPayExternal gatewayExterno;

    public PayExternalAdapter(GatewayPayExternal gatewayExterno) {
        this.gatewayExterno = gatewayExterno;
    }

    @Override
    public void debitar(double valor) {
        double valorEmCentavos = valor * 100.0;
        
        this.gatewayExterno.executeTransaction(valorEmCentavos);
    }
}