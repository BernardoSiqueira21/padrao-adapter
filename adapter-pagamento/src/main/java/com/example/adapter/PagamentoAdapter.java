package com.example.adapter;

public class PagamentoAdapter implements IPagamento {

    private PagamentoCartao pagamentoCartao;

    public PagamentoAdapter(PagamentoCartao pagamentoCartao) {
        this.pagamentoCartao = pagamentoCartao;
    }

    @Override
    public String realizarPagamento() {
        return pagamentoCartao.pagarComCartao();
    }
}