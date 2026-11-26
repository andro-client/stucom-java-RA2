/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen_simulacro_ra2;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author andro
 */
public class Examen_simulacro_RA2 {

    public static void main(String[] args) {
        ArrayList<String> Steam = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            Steam.add("empty");
        }
        int opcion;
        boolean running = true;
        do {
            opcion = menu_principal();
            switch (opcion) {
                case 1:
                    addGame(Steam);
                    break;
                case 2:
                    searchGame(Steam);
                    break;
                case 3:
                    showGames(Steam);
                    break;
                case 4:
                    quantityGames(Steam);
                    break;
                case 5:

                    running = false;
                    break;
            }
        } while (running);
        System.out.println("Shutting down...");
    }

    public static int menu_principal() {
        Scanner s = new Scanner(System.in);
        System.out.println("Videogames list from Steam.");
        System.out.println("1. Add game name by index.");
        System.out.println("2. Search for game name by name.");
        System.out.println("3. Show all games.");
        System.out.println("4. Show how many games there are.");
        System.out.println("5. Exit.");
        int input = s.nextInt();
        return input;
    }

    public static boolean addGame(ArrayList<String> array) {
        String name = gameName();
        int position = gamePosition() - 1;
        boolean return_value;
        if (array.contains(name)) {
            System.out.println("Game already exists!");
            return_value = false;
        } else if (!("empty").equals(array.get(position))) {
            System.out.println("This position is ocupied!");
            return_value = false;
        } else {
            System.out.printf("Game %s added successfully to position %d.\n", name, position + 1);
            array.add(1, name);
            return_value = true;
        }
        System.out.println("Return value: " + return_value);
        return return_value;
    }

    public static int searchGame(ArrayList<String> array) {
        String name = gameName();
        String option;
        int return_value;
        if (!array.contains(name)) {
            System.out.println("Game doesn't exist!");
            return_value = -1;
        } else {
            option = searchMenu();
            if (option.equalsIgnoreCase("M")) {
                return_value = 0;
            } else {
                for (int i = 0; i < array.size(); i++) {
                    if (array.get(i).equals(name)) {
                        array.remove(i);
                    }
                }
                return_value = 1;
            }
        }
        System.out.println("Return value: " + return_value);
        return return_value;
    }

    public static void showGames(ArrayList<String> array) {
        for (int i = 0; i < array.size(); i++) {
            if (i != array.size() - 1) {
                if (!("empty").equals(array.get(i))) {
                    System.out.print(array.get(i) + ", ");
                }
            } else {
                if (!("empty").equals(array.get(i))) {
                    System.out.println(array.get(i));
                }
            }
        }
    }

    public static void quantityGames(ArrayList<String> array) {
        int counter = 0;
        for (int i = 0; i < array.size(); i++) {
            if (!("empty").equals(array.get(i))) {
                counter++;
            }
        }
        System.out.println("Total videogames added: " + counter);
    }

    public static String gameName() {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the name of the game:");
        String name = s.nextLine();
        return name;
    }

    public static int gamePosition() {
        Scanner s = new Scanner(System.in);
        int pos;
        do {
            System.out.println("Enter the position of the game: (1-9)");
            pos = s.nextInt();
            s.nextLine();
        } while (pos < 1 || pos > 9);
        return pos;
    }

    public static String searchMenu() {
        Scanner s = new Scanner(System.in);
        String input;
        do {
            System.out.println("The game exists, what would you like to do with it?");
            System.out.println("(M) Modify");
            System.out.println("(D) Delete");
            input = s.nextLine();
        } while (!input.equalsIgnoreCase("D") && !input.equalsIgnoreCase("M"));
        return input;
    }
}
