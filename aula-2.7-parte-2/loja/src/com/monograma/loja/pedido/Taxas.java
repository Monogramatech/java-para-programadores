package com.monograma.loja.pedido;

public final class Taxas {
    public static final double FRETE = 15;

    private Taxas() {}

    public static double comFrete(double valor) { return valor + FRETE; }
}
