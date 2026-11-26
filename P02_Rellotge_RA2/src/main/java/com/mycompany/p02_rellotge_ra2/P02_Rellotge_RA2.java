/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p02_rellotge_ra2;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author andro
 */
public class P02_Rellotge_RA2 {

    public static void main(String[] args) {
        int[] reloj = new int[4];
        int opc;
        iniciarReloj(reloj);
        do {
            mostrarReloj(reloj);
            opc = menu();
            switch (opc) {
                case 1:
                    adelantarHora(reloj);
                    break;
                case 2:
                    retrasarHora(reloj);
                    break;
                case 3:
                    adelantarMinuto(reloj);
                    break;
                case 4:
                    retrasarMinuto(reloj);
                    break;
            }
        } while (opc != 0);
    }

    public static void iniciarReloj(int[] array) {
        Arrays.fill(array, 0);
    }

    public static void mostrarReloj(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1) {
                System.out.print(array[i] + "\n");
            } else if (i == array.length / 2 - 1) {
                System.out.print(array[i] + ":");
            } else {
                System.out.print(array[i]);
            }

        }
    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);
        String LINES = "----------------------------------------------";
        System.out.println(LINES);
        System.out.println("1. Adelantar hora");
        System.out.println("2. Retrasar hora");
        System.out.println("3. Adelantar minuto");
        System.out.println("4. Retrasar minuto");
        System.out.println(LINES);
        System.out.println("Escoja un valor del menu para continuar:");
        int input = scanner.nextInt();
        return input;
    }

    public static void adelantarHora(int[] array) {
        int hours = array[0] * 10 + array[1];
        hours = (hours + 1) % 24;
        array[0] = hours / 10;
        array[1] = hours % 10;
    }

    public static void retrasarHora(int[] array) {
        int hours = array[0] * 10 + array[1];
//        if (array[0] == 0 && array[1] == 0) {
//            hours = 23;
//            array[0] = hours / 10;
//            array[1] = hours % 10;
//        } else {
//            hours = (hours - 1) % 24;
//            array[0] = hours / 10;
//            array[1] = hours % 10;
//        }
        hours = (hours + 23) % 24;
        array[0] = hours / 10;
        array[1] = hours % 10;
    }

    public static void adelantarMinuto(int[] array) {
        int minutes = array[2] * 10 + array[3];
        if (minutes == 59) {
            adelantarHora(array);
        }
        minutes = (minutes + 1) % 60;
        array[2] = minutes / 10;
        array[3] = minutes % 10;
    }

    public static void retrasarMinuto(int[] array) {
        int minutes = array[2] * 10 + array[3];
        if (minutes == 0) {
            retrasarHora(array);
        }
        minutes = (minutes + 59) % 60;
        array[2] = minutes / 10;
        array[3] = minutes % 10;
    }
}
