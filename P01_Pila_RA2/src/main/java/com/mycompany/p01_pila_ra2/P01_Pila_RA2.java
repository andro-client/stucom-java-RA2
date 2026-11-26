/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p01_pila_ra2;

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author andro
 */
public class P01_Pila_RA2 {

    public static void main(String[] args) {
        int array[] = new int[10];
        Arrays.fill(array, -1);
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

    public static void apilar(int[] list) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduzca un numero para poner en la pila:");
        int input = scanner.nextInt();
        boolean apilado = false;
        for (int i = 9; i >= 0; i--) {
            if (list[i] == -1) {
                System.out.printf("Anadiendo el valor %d a la posicion %d\n", input, i + 1);
                list[i] = input;
                apilado = true;
                break;
            }
        }
        if (!apilado) {
            System.out.println("La pila esta llena");
        }
    }

    public static void desapilar(int[] list) {
        boolean desapilado = false;
        System.out.println("En proceso de extraccion del ultimo valor de la pila...");
        for (int i = 0; i < list.length; i++) {
            if (list[i] != -1) {
                System.out.printf("Extrayendo el valor %d de la posicion %d\n", list[i], i + 1);
                list[i] = -1;
                desapilado = true;
                break;
            }
        }
        if (!desapilado) {
            System.out.println("La pila esta vacia");
        }
    }

    public static void mostrarPrimero(int[] list) {
        boolean buida = true;
        for (int i = 0; i < list.length; i++) {
            if (list[i] != -1) {
                System.out.printf("El primer elemento de salir de la pila es: %d en la posicion %d\n", list[i], i + 1);
                buida = false;
                break;
            }
        }
        if (buida) {
            System.out.println("La pila esta vacia");
        }
    }

    public static void mostrarUltimo(int[] list) {
        boolean buida = true;
        for (int i = list.length - 1; i >= 0; i--) {
            if (list[i] != -1) {
                System.out.printf("El ultimo elemento de salir de la pila es: %d en la posicion %d\n", list[i], i + 1);
                buida = false;
                break;
            }
        }
        if (buida) {
            System.out.println("La pila esta vacia");
        }
    }
}
