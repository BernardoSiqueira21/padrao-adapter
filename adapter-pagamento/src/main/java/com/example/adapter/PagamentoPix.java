package com.example.adapter;

public class PagamentoPix implements IPagamento {

    @Override
    public String realizarPagamento() {
        return "Pagamento realizado via PIX";
    }
}