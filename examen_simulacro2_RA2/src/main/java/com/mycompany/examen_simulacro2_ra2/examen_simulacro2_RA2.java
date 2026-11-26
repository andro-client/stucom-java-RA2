/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen_simulacro2_ra2;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author andro
 */
public class examen_simulacro2_RA2 {

    public static void main(String[] args) {
        ArrayList<Integer> taquillas = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            taquillas.add(0);
        }
        int opc;
        boolean running = true;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    usarTaquilla(taquillas);
                    break;
                case 2:
                    liberarTaquilla(taquillas);
                    break;
                case 3:
                    mostrarEstado(taquillas);
                    break;
                case 4:
                    totalTaquilla(taquillas);
                    break;
                case 5:
                    running = false;
                    taquillas.clear();
                    break;
            }
        } while (running);
        System.out.println("Saliendo del programa...");
    }

    public static int menu() {
        Scanner s = new Scanner(System.in);
        int input;
        System.out.println("Bienvenido al gestor de taquillas.\nEscoja una opcion del menu.");
        System.out.println("1. Usar taquilla");
        System.out.println("2. Liberar taquilla");
        System.out.println("3. Mostrar estado de taquilla");
        System.out.println("4. Calcular el total de ocupacion");
        System.out.println("5. Salir");
        System.out.println("Introduzca el valor del menu:");
        input = s.nextInt();
        return input;
    }

    public static boolean usarTaquilla(ArrayList<Integer> array) {
        boolean returnValue;
        int numero = entradaNumero();
        int arrayNumero = numero - 1;
        if (array.get(arrayNumero) == 0) {
            array.set(arrayNumero, 1);
            System.out.printf("Taquilla %d asignada. La taquilla ahora esta en uso.\n", numero);
            returnValue = true;
            return returnValue;
        } else {
            System.out.printf("La taquilla %d ya esta en uso.\n", numero);
            returnValue = false;
            return returnValue;
        }
    }

    public static boolean liberarTaquilla(ArrayList<Integer> array) {
        boolean returnValue;
        int numero = entradaNumero();
        int arrayNumero = numero - 1;
        if (array.get(arrayNumero) == 1) {
            array.set(arrayNumero, 0);
            System.out.printf("Taquilla %d liberada. La taquilla ahora esta disponible.\n", numero);
            returnValue = true;
            return returnValue;
        } else {
            System.out.printf("La taquilla %d ya estaba disponible.\n", numero);
            returnValue = false;
            return returnValue;
        }
    }

    public static void mostrarEstado(ArrayList<Integer> array) {
        System.out.print("Vestuario: [");
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i) == 1) {
                System.out.print("en uso");
                if (i != array.size() - 1) {
                    System.out.print(", ");
                } else {
                    System.out.print("]\n");
                }
            } else {
                System.out.print("disponible");
                if (i != array.size() - 1) {
                    System.out.print(", ");
                } else {
                    System.out.print("]\n");
                }
            }
        }
    }

    public static int totalTaquilla(ArrayList<Integer> array) {
        int counter = 0;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i) == 1) {
                counter++;
            }
        }
        System.out.printf("Actualmente hay un total de %d taquillas en uso de las %d disponibles.\n", counter, array.size());
        return counter;
    }

    public static int entradaNumero() {
        Scanner s = new Scanner(System.in);
        int input;
        do {
            System.out.println("Introduzca el numero de la taquilla (1-10):");
            input = s.nextInt();
            s.nextLine();
        } while (input < 1 || input > 10);
        return input;
    }
}
