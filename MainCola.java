/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;
import java.util.Scanner;
/**
 *
 * @author jesus
 */
public class MainCola {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Cola cola = new Cola();
        int opcion = 0;

        do {
            System.out.println();
            System.out.println("=========================================");
            System.out.println("          MENU DE NUESTRA COLA");
            System.out.println("=========================================");
            System.out.println("  1. Encolar dato (enqueue)");
            System.out.println("  2. Desencolar dato (dequeue)");
            System.out.println("  3. Ver el frente (peek)");
            System.out.println("  4. Comprobar si esta vacia");
            System.out.println("  5. Ver tamanio y mostrar cola");
            System.out.println("  6. Salir");
            System.out.println("=========================================");
            System.out.print("Elige una opcion: ");

            opcion = teclado.nextInt();

            System.out.println();

            switch (opcion) {

                case 1:
                    System.out.print("Ingresa el numero a encolar: ");
                    int dato = teclado.nextInt();
                    cola.enqueue(dato);
                    System.out.println("Dato encolado correctamente.");
                    break;

                case 2:

                    try {
                        int eliminado = cola.dequeue();
                        System.out.println("Elemento desencolado: " + eliminado);

                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());

                    }

                    break;

                case 3:
                    try {
                        System.out.println("El frente actual es: " + cola.peek());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 4:
                    if (cola.isEmpty()) {
                        System.out.println("La cola esta vacia.");
                    } else {
                        System.out.println("La cola contiene elementos.");
                    }

                    break;

                case 5:
                    System.out.println("Tamanio actual: " + cola.getTamanio());
                    cola.mostrarCola();
                    break;

                case 6:
                    System.out.println("Cerrando el programa...");
                    break;

                default:

                    System.out.println("Opcion no valida. Intenta nuevamente.");

            }

        } while (opcion != 6);

        teclado.close();

    }

}

