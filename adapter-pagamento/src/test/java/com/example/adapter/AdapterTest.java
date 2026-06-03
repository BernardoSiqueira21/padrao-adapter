package com.example.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdapterTest {

    @Test
    void devePagarViaPix() {

        Cliente cliente =
                new Cliente(new PagamentoPix());

        assertEquals(
                "Pagamento realizado via PIX",
                cliente.efetuarPagamento()
        );
    }

    @Test
    void devePagarViaCartaoUsandoAdapter() {

        Cliente cliente =
                new Cliente(
                        new PagamentoAdapter(
                                new PagamentoCartao()));

        assertEquals(
                "Pagamento realizado via Cartão",
                cliente.efetuarPagamento()
        );
    }
}