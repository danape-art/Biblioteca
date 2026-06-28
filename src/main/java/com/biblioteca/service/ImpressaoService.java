package com.biblioteca.service;

public class ImpressaoService {



    public void imprimir(Object obj) {
        System.out.println(obj.toString());
    }

    public void imprimir(String texto) {
        System.out.println("Texto: " + texto);
    }
}