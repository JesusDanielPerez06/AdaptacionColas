/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author jesus
 */
public class NodoCola {
    private int dato;
    private NodoCola siguiente;

    // Constructor que inicializa el nodo sin enlace siguiente
    public NodoCola(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Constructor que permite inicializar el nodo con un enlace
    public NodoCola(int dato, NodoCola siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

    // Obtiene el dato almacenado
    public int getDato() {
        return dato;
    }

    // Modifica el dato almacenado
    public void setDato(int dato) {
        this.dato = dato;
    }

    // Obtiene la referencia al siguiente nodo
    public NodoCola getSiguiente() {
        return siguiente;
    }

    // Modifica la referencia al siguiente nodo
    public void setSiguiente(NodoCola siguiente) {
        this.siguiente = siguiente;
    }

}

