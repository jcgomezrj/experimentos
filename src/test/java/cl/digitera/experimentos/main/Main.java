package cl.digitera.experimentos.main;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // números aleatorios
        List<Integer> listaEnteros = null;
        double numero = 0;
        long tiempoInicial = 0;
        long tiempoFinal = 0;

        // ArrayList
        listaEnteros = new ArrayList<>();
        System.out.println("Generando cinco millones de números aleatorios y guardarlos en ArrayList.");
        tiempoInicial = System.nanoTime();
        for (int i = 0; i < 5_000_000; i++) {
            numero = Math.random() * i;
            listaEnteros.add((int) numero);
        }
        tiempoFinal = (System.nanoTime() - tiempoInicial) / (1_000_000);
        System.out.println("Tiempo en milisegundos: " + tiempoFinal);
        System.out.println("Elementos creados en lista: " + listaEnteros.size());

        // LinkedList
        listaEnteros = new LinkedList<>();
        System.out.println("Generando cinco millones de números aleatorios y guardarlos en LinkedList.");
        tiempoInicial = System.nanoTime();
        for (int i = 0; i < 5_000_000; i++) {
            numero = Math.random() * i;
            listaEnteros.add((int) numero);
        }
        tiempoFinal = (System.nanoTime() - tiempoInicial) / (1_000_000);
        System.out.println("Tiempo en milisegundos: " + tiempoFinal);
        System.out.println("Elementos creados en lista: " + listaEnteros.size());

    }
}