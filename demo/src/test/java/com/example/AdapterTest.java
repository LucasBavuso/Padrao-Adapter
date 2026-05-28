package com.example;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class AdapterTest {

    @Test
    public void deveProcessarPagamentoComAdapter() {
        GatewayPayExternal gatewayExterno = new GatewayPayExternal();
        
        ProcessadorPagamento processador = new PayExternalAdapter(gatewayExterno);

        assertDoesNotThrow(() -> {
            processador.debitar(150.50); 
        }, "O adaptador deveria traduzir e executar a chamada sem erros.");
    }

    @Test
    public void deveGarantirPolimorfismo() {
        GatewayPayExternal gateway = new GatewayPayExternal();
        ProcessadorPagamento processador = new PayExternalAdapter(gateway);

        assertTrue(processador instanceof ProcessadorPagamento, 
            "O adaptador deve ser uma instância da interface Target do sistema.");
    }
}