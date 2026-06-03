package com.example.adapter;

public class Main {

    public static void main(String[] args) {

        Cliente clientePix =
                new Cliente(new PagamentoPix());

        System.out.println(
                clientePix.efetuarPagamento());

        Cliente clienteCartao =
                new Cliente(
                        new PagamentoAdapter(
                                new PagamentoCartao()));

        System.out.println(
                clienteCartao.efetuarPagamento());
    }
}