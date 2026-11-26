/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p04_blackjack_ra2;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author andro
 */
public class P04_BlackJack_RA2 {

    public static void main(String[] args) {
        int puntuacionMaquina;
        int puntuacionJugador;
        boolean otraPartida;
        do {
            puntuacionJugador = cartasJugador();
            puntuacionMaquina = cartasMaquina();
            mostrarGanador(puntuacionJugador, puntuacionMaquina);
            otraPartida = jugarOtraPartida();
        } while (otraPartida);
        System.out.println("Hasta luego!");
    }

    public static int cartasJugador() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int carta = 0;
        String entrada;
        boolean continuar = false;
        boolean over = false;
        do {
            carta += random.nextInt(11);
            System.out.println("Valor de la(s) carta(s) = " + carta);
            if (carta > 21) {
                System.out.println("Has perdido!");
                over = true;
            }
            if (!over) {
                do {
                    System.out.println("Desea continuar? (S/N)");
                    entrada = scanner.nextLine();
                    if (entrada.equalsIgnoreCase("S")) {
                        continuar = true;
                    }
                } while (!("S").equalsIgnoreCase(entrada) || !("N").equalsIgnoreCase(entrada));
            }
        } while (continuar);
        return carta;
    }

    public static int cartasMaquina() {
        Random random = new Random();
        int carta = 0;
        do {
            carta += random.nextInt(11);
        } while (carta >= 16);
        System.out.println(carta);
        if (carta > 21) {
            System.out.println("Superado 21!");
        }
        return carta;
    }

    public static void mostrarGanador(int puntuacion1, int puntuacion2) {
        if (puntuacion1 > 21 || puntuacion1 < puntuacion2 && puntuacion2 <= 21) {
            System.out.println("El jugador ha perdido!");
        } else {
            System.out.println("El jugador ha ganado!");
        }

    }

    public static boolean jugarOtraPartida() {
        Scanner scanner = new Scanner(System.in);
        String entrada;
        boolean continuar;
        do {
            System.out.println("Desea continuar? (S/N)");
            entrada = scanner.nextLine();
            if (entrada.equalsIgnoreCase("S")) {
                continuar = true;
            }
        } while (entrada.equalsIgnoreCase("S") || entrada.equalsIgnoreCase("N"));
        return true;
    }

}
