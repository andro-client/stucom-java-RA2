/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p02_rellotge_ra2_arraylist;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author andro
 */
public class P02_Rellotge_RA2_Arraylist {

    public static void main(String[] args) {
        ArrayList<Integer> reloj = new ArrayList<>();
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

    public static void iniciarReloj(ArrayList<Integer> array) {
        for (int i = 0; i <= 3; i++) {
            array.add(0);
        }
    }

    public static void mostrarReloj(ArrayList<Integer> array) {
        System.out.println(""+array.get(0)+array.get(1)+":"+array.get(2)+array.get(3));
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

    public static void adelantarHora(ArrayList<Integer> array) {
        int hours = array.get(0) * 10 + array.get(1);
        hours = (hours + 1) % 24;
        array.set(0, hours / 10);
        array.set(1, hours % 10);
    }

    public static void retrasarHora(ArrayList<Integer> array) {
        int hours = array.get(0) * 10 + array.get(1);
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
        array.set(0, hours / 10);
        array.set(1, hours % 10);
    }

    public static void adelantarMinuto(ArrayList<Integer> array) {
        int minutes = array.get(2) * 10 + array.get(3);
        if (minutes == 59) {
            adelantarHora(array);
        }
        minutes = (minutes + 1) % 60;
        array.set(2, minutes / 10);
        array.set(3, minutes % 10);
    }

    public static void retrasarMinuto(ArrayList<Integer> array) {
        int minutes = array.get(2) * 10 + array.get(3);
        if (minutes == 0) {
            retrasarHora(array);
        }
        minutes = (minutes + 59) % 60;
        array.set(2, minutes / 10);
        array.set(3, minutes % 10);
    }
}
