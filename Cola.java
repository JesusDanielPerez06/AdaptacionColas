/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author jesus
 */
public class Cola {
    private NodoCola frente;
    private NodoCola fin;
    private int tamanio;

    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    public void enqueue(int dato) {

        NodoCola nuevo = new NodoCola(dato);

        if (isEmpty()) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }

        fin = nuevo;

        tamanio++;
    }

    public int dequeue() {

        if (isEmpty()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        int eliminado = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }

        tamanio--;

        return eliminado;
    }

    public int peek() {

        if (isEmpty()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        return frente.getDato();
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void mostrarCola() {

        if (isEmpty()) {
            System.out.println("La cola esta vacia");
            return;
        }

        NodoCola auxiliar = frente;

        System.out.print("Frente -> ");

        while (auxiliar != null) {
            System.out.print("[" + auxiliar.getDato() + "] -> ");
            auxiliar = auxiliar.getSiguiente();
        }

        System.out.println("null <- Fin");
    }
}
