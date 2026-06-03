package com.example.adapter;

public class Cliente {

    private IPagamento pagamento;

    public Cliente(IPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public String efetuarPagamento() {
        return pagamento.realizarPagamento();
    }
}