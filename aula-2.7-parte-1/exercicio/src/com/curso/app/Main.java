package com.curso.app;

import com.curso.banco.Conta;

public class Main {
    public static void main(String[] args) {
        Conta conta = new Conta();
        conta.depositar(100);
        System.out.println(conta.getSaldo());
    }
}
