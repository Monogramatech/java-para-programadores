package com.curso.app;

import com.curso.modelo.Usuario;

public class Main {
    public static void main(String[] args) {
        Usuario u = new Usuario("Ana");
        System.out.println(u.getNome());
    }
}
