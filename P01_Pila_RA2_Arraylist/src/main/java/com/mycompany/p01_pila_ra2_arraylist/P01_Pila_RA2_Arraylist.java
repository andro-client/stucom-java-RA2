/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p01_pila_ra2_arraylist;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author andro
 */
public class P01_Pila_RA2_Arraylist {

    public static void main(String[] args) {
        ArrayList<Integer> array = new ArrayList<>();
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    apilar(array);
                    break;
                case 2:
                    desapilar(array);
                    break;
                case 3:
                    mostrarPrimero(array);
                    break;
                case 4:
                    mostrarUltimo(array);
                    break;
            }
        } while (opc != 0);
    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);
        String LINES = "----------------------------------------";
        System.out.println(LINES);
        System.out.println("1. Apilar");
        System.out.println("2. Desapilar");
        System.out.println("3. Mostrar primero");
        System.out.println("4. Mostrar ultimo");
        System.out.println(LINES);
        System.out.println("Escoja una opcion del menu:");
        int opcion = scanner.nextInt();
        return opcion;
    }

    public static void apilar(ArrayList<Integer> array) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduzca un numero para poner en la pila:");
        int input = scanner.nextInt();
        array.addFirst(input);
    }

    public static void desapilar(ArrayList<Integer> array) {
        if (!array.isEmpty()) {
            System.out.println("En proceso de extraccion del ultimo valor de la pila...");
            array.removeLast();
        } else {
            System.out.println("La pila esta vacia");
        }

    }

    public static void mostrarPrimero(ArrayList<Integer> array) {
        if (!array.isEmpty()) {
            System.out.println("El ultimo valor al salir es: " + array.getFirst());
        } else {
            System.out.println("La pila esta vacia");
        }
    }

    public static void mostrarUltimo(ArrayList<Integer> array) {
        if (!array.isEmpty()) {
            System.out.println("El primer valor al salir es: " + array.getLast());
        } else {
            System.out.println("La pila esta vacia");
        }

    }
}
