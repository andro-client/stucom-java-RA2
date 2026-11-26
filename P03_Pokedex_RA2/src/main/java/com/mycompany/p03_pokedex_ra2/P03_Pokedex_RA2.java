/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p03_pokedex_ra2;

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author andro
 */
public class P03_Pokedex_RA2 {

    public static void main(String[] args) {
        String[] Pokedex = new String[151];
        boolean running = true;
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    fillPokedexAuto(Pokedex);
                    break;
                case 2:
                    addPokemon(Pokedex);
                    break;
                case 3:
                    addPokemonatPosition(Pokedex);
                    break;
                case 4:
                    deletePokemon(Pokedex);
                    break;
                case 5:
                    deletePokemonatPosition(Pokedex);
                    break;
                case 6:
                    findPokemon(Pokedex);
                    break;
                case 7:
                    showAllPokemon(Pokedex);
                    break;
                case 8:
                    getPokemonatPosition(Pokedex);
                    break;
                case 9:
                    countPokemon(Pokedex);
                    break;
                case 10:
                    hackPokedex(Pokedex);
                    break;
                case 11:
                    erasePokedexInfo(Pokedex);
                    break;
                case 12: //EXIT
                    running = false;
                    break;
                default:
                    System.out.println("Please choose an option from the menu (1-12).");
            }
        } while (running != false);
        System.out.println("Shutting down...");
    }

    public static int menu() {
        int input;
        Scanner scanner = new Scanner(System.in);
        String LINES = "-------------------------------------";
        System.out.println(LINES);
        System.out.println("       Welcome to Java Pokedex");
        System.out.println(LINES);
        System.out.println("1. Fill Pokedex auto");
        System.out.println("2. Add Pokemon");
        System.out.println("3. Add Pokemon at position");
        System.out.println("4. Delete Pokemon");
        System.out.println("5. Delete Pokemon at Position");
        System.out.println("6. Find Pokemon");
        System.out.println("7. Show All Pokemon");
        System.out.println("8. Get Pokemon at Position");
        System.out.println("9. Count Pokemon");
        System.out.println("10. Hack Pokedex");
        System.out.println("11. Erase Pokedex info");
        System.out.println("12. Exit");
        System.out.println(LINES);
        System.out.println("Choose an option from the menu:");
        input = scanner.nextInt();
        return input;
    }

    public static void fillPokedexAuto(String[] array) {
        String LINES = "-------------------------------------";
        System.out.println(LINES);
        String[] iniciales = {"Picachu", "Charmander", "Bulbasur", "Squirtle", "Eevee"};
        for (int i = 0; i < iniciales.length; i++) {
            if (iniciales[i].equals(array[i])) {
                System.out.println("This default Pokemon already exists in the Pokedex.");
            } else {
                array[i] = iniciales[i];
                System.out.printf("%s is at the position %d in the Pokedex.\n", iniciales[i], i + 1);
            }
        }
    }

    public static void addPokemon(String[] array) {
        String LINES = "-------------------------------------";
        Scanner scanner = new Scanner(System.in);
        boolean added;
        boolean registered;
        System.out.println(LINES);
        do {
            added = false;
            registered = false;
            System.out.println("Write the name of the Pokemon you want to register:");
            String namePokemon = scanner.nextLine();
            for (int i = 0; i < array.length; i++) {
                if (namePokemon.equals(array[i])) {
                    System.out.println("This Pokemon is already registered.");
                    registered = true;
                    System.out.println(LINES);
                    break;
                }
            }

            if (!registered) {
                for (int i = 0; i < array.length; i++) {
                    if (array[i] == null) {
                        System.out.printf("Pokemon %s added at position %d.\n", namePokemon, i + 1);
                        array[i] = namePokemon;
                        added = true;
                        break;
                    }
                }
            }
        } while (!added);

    }

    public static void addPokemonatPosition(String[] array) {
        String LINES = "-------------------------------------";
        String namePokemon;
        Scanner scanner = new Scanner(System.in);
        boolean added;
        boolean registered;
        boolean occupied;
        int positionPokemon;
        int arrayPosition;
        System.out.println(LINES);
        do {
            added = false;
            do {
                registered = false;
                System.out.println("Write the name of the Pokemon you want to register:");
                namePokemon = scanner.nextLine();
                for (int i = 0; i < array.length; i++) {
                    if (namePokemon.equals(array[i])) {
                        System.out.println("This Pokemon is already registered.");
                        registered = true;
                        System.out.println(LINES);
                        break;
                    }
                }
            } while (registered);
            do {
                occupied = false;
                System.out.println("Write the position of the Pokemon you want to register:");
                positionPokemon = scanner.nextInt();
                arrayPosition = positionPokemon - 1;
                scanner.nextLine();
                if (array[arrayPosition - 1] != null) {
                    System.out.println("This position is already ocupied.");
                    System.out.println(LINES);
                    occupied = true;
                }
            } while (positionPokemon >= 1 && positionPokemon <= 151 && occupied);
            if (!registered) {
                array[arrayPosition] = namePokemon;
                added = true;
            }
        } while (!added);
    }

    public static void deletePokemon(String[] array) {
        String LINES = "-------------------------------------";
        String namePokemon;
        boolean exists = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println(LINES);
        System.out.println("Write the name of the Pokemon you want to delete:");
        namePokemon = scanner.nextLine();
        for (int i = 0; i < array.length; i++) {
            if (namePokemon.equals(array[i])) {
                array[i] = null;
                exists = true;
                System.out.println(namePokemon + " is deleted.");
                System.out.println(LINES);
                break;
            }
        }
        if (!exists) {
            System.out.println("This Pokemon doesn't exist in the Pokedex.");
        }
    }

    public static void deletePokemonatPosition(String[] array) {
        String LINES = "-------------------------------------";
        int positionPokemon;
        Scanner scanner = new Scanner(System.in);
        System.out.println(LINES);
        System.out.println("Write the number of the position you want to delete:");
        positionPokemon = scanner.nextInt();
        int arrayPosition = positionPokemon - 1;
        if (array[arrayPosition] != null) {
            System.out.printf("The Pokemon %s from the position %d was deleted successfully.\n", array[arrayPosition], positionPokemon);
            array[arrayPosition] = null;
        } else {
            System.out.println("This Pokemon doesn't exist.");
        }

    }

    public static void findPokemon(String[] array) {
        String LINES = "-------------------------------------";
        String namePokemon;
        boolean exists = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println(LINES);
        System.out.println("Write the name of the Pokemon you want to find:");
        namePokemon = scanner.nextLine();
        for (int i = 0; i < array.length; i++) {
            if (namePokemon.equals(array[i])) {
                System.out.printf("The Pokemon %s exists at the position %d.\n", array[i], i + 1);
                exists = true;
                break;
            }
        }
        if (!exists) {
            System.out.println("This Pokemon doesn't exist.");
        }
    }

    public static void showAllPokemon(String[] array) {
        String LINES = "-------------------------------------";
        System.out.println(LINES);
        boolean none = true;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null) {
                System.out.printf("- %s\n", array[i]);
                none = false;
            }
        }
        if (none) {
            System.out.println("This Pokedex doesn't have any Pokemons");
        }
    }

    public static void getPokemonatPosition(String[] array) {
        String LINES = "-------------------------------------";
        int positionPokemon;
        Scanner scanner = new Scanner(System.in);
        System.out.println(LINES);
        System.out.println("Write the number of the position you want to get:");
        positionPokemon = scanner.nextInt();
        int arrayPosition = positionPokemon - 1; 
        if (array[arrayPosition] != null) {
            System.out.printf("%s is at the position %d in the Pokedex.\n", array[arrayPosition], positionPokemon);
        }
        else {
            System.out.println("No Pokemon exists at this position");
        }
    }

    public static void countPokemon(String[] array) {
        int counter = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null) {
                counter++;
            }
        }
        if (counter > 0) {
        System.out.printf("There are %d Pokemons in the Pokedex.\n", counter);
        } else {
            System.out.println("There are no Pokemons in the Pokedex");
        }
    }

    public static void hackPokedex(String[] array) {
        for (int i = 0; i <= 100; i++) {
            array[i] = "Ditto";
        }
        System.out.println("Pokedex Hacked.");
    }

    public static void erasePokedexInfo(String[] array) {
        Arrays.fill(array, null);
        System.out.println("Erased all information in the Pokedex.");
    }

}
