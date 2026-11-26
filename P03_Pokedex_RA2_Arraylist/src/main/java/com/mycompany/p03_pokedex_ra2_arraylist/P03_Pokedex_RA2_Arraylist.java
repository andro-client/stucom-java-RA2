/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.p03_pokedex_ra2_arraylist;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author andro
 */
public class P03_Pokedex_RA2_Arraylist {

    public static void main(String[] args) {
        ArrayList<String> Pokedex = new ArrayList<>();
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
        System.out.println("3. Add Pokemon at Position");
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

    public static void fillPokedexAuto(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        System.out.println(LINES);
        String[] iniciales = {"Pikachu", "Charmander", "Bulbasaur", "Squirtle", "Eevee"};

        for (int i = 0; i < iniciales.length; i++) {
            if (array.contains(iniciales[i])) {
                System.out.println(iniciales[i] + " is already in the Pokedex!");
            } else {
                array.add(iniciales[i]);
                System.out.printf("Pokemon %s added at position %d\n", iniciales[i], array.size());
            }
        }
    }

    public static void addPokemon(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        Scanner scanner = new Scanner(System.in);
        String namePokemon;
        boolean nameF = false;
        int position = 0;
        System.out.println(LINES);
        do {
            System.out.println("Give a name for the Pokemon you want to add:");
            namePokemon = scanner.nextLine();
            if (array.contains(namePokemon)) {
                System.out.println("This Pokemon is already in the Pokedex!");
            } else {
                array.add(namePokemon);
                nameF = true;
                for (int i = 0; i < array.size(); i++) {
                    if (array.get(i).equals(namePokemon)) {
                        position = i + 1;
                    }
                }
                System.out.printf("Pokemon %s has been added to the position %d\n", namePokemon, position);
            }
        } while (!nameF);
    }

    public static void addPokemonatPosition(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        String namePokemon;
        int positionPokemon;
        boolean nameF = false;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Give a position you want to asign a Pokemon to:");
            positionPokemon = scanner.nextInt();
            scanner.nextLine();
        } while (positionPokemon < 1);
        int arrayPosition = positionPokemon - 1;
        while (array.size() <= arrayPosition) {
            array.add(null);
        }
        do {
            System.out.println("Give a name for the Pokemon you want to add:");
            namePokemon = scanner.nextLine();
            if (array.contains(namePokemon)) {
                System.out.println("This Pokemon is already in the Pokedex!");
            } else {
                array.set(arrayPosition, namePokemon);
                nameF = true;
                System.out.printf("Pokemon %s has been added to the position %d\n", namePokemon, positionPokemon);
            }
        } while (!nameF);

    }

    public static void deletePokemon(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        Scanner scanner = new Scanner(System.in);
        String namePokemon;
        boolean nameF = false;
        System.out.println(LINES);
        if (array.isEmpty()) {
            System.out.println("There are no Pokemons caught!");
        } else {
            do {
                System.out.println("Give a name for the Pokemon you want to delete:");
                namePokemon = scanner.nextLine();
                if (!array.contains(namePokemon)) {
                    System.out.println("This Pokemon is not in the Pokedex!");
                } else {
                    array.remove(namePokemon);
                    nameF = true;
                }
            } while (!nameF);
        }
    }

    public static void deletePokemonatPosition(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        Scanner scanner = new Scanner(System.in);
        int positionPokemon;
        boolean nameF = false;
        System.out.println(LINES);
        if (array.isEmpty()) {
            System.out.println("There are no Pokemons caught!");
        } else {
            do {
                System.out.printf("Give a position for the Pokemon you want to delete (1-%d, -1 to cancel):\n", array.size());
                positionPokemon = scanner.nextInt();
                scanner.nextLine();

                if (positionPokemon == -1) {
                    break;
                }

                int arrayPosition = positionPokemon - 1;

                if (arrayPosition < 0 || arrayPosition >= array.size()) {
                    System.out.println("This position doesn't exist!");
                } else if (array.get(arrayPosition) == null) {
                    System.out.println("This Pokemon is not in the Pokedex!");
                } else {
                    System.out.printf("Pokemon %s has been deleted.\n", array.get(arrayPosition));
                    array.remove(arrayPosition);
                    nameF = true;
                }
            } while (!nameF);
        }
    }

    public static void findPokemon(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        String namePokemon;
        boolean exists = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println(LINES);
        System.out.println("Write the name of the Pokemon you want to find:");
        namePokemon = scanner.nextLine();
        if (!array.contains(namePokemon)) {
            System.out.println("This Pokemon doesn't exist!");
        } else {
            for (int i = 0; i < array.size(); i++) {
                if (array.get(i).equals(namePokemon)) {
                    System.out.printf("Pokemon %s is at the position %d\n", array.get(i), i + 1);
                    break;
                }
            }
        }
    }

    public static void showAllPokemon(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        System.out.println(LINES);
        boolean none = true;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i) != null) {
                System.out.printf("- %s\n", array.get(i));
                none = false;
            }
        }
        if (none) {
            System.out.println("This Pokedex doesn't have any Pokemons");
        }
    }

    public static void getPokemonatPosition(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        int positionPokemon;
        int arrayPosition;
        Scanner scanner = new Scanner(System.in);
        System.out.println(LINES);
        if (array.isEmpty()) {
            System.out.println("No Pokemons found!");
        } else {
            do {
                System.out.printf("Write the number of the position you want to get: (max. Position %d)\n", array.size());
                positionPokemon = scanner.nextInt();
                arrayPosition = positionPokemon - 1;
            } while (positionPokemon < 1 || positionPokemon > array.size());
            if (array.get(arrayPosition) != null) {
                System.out.printf("%s is at the position %d in the Pokedex.\n", array.get(arrayPosition), positionPokemon);
            } else {
                System.out.println("No Pokemon exists at this position");
            }
        }
    }

    public static void countPokemon(ArrayList<String> array) {
        int counter = 0;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i) != null) {
                counter++;
            }
        }
        if (counter > 0) {
            System.out.printf("There are %d Pokemons in the Pokedex.\n", counter);
        } else {
            System.out.println("There are no Pokemons in the Pokedex");
        }
    }

    public static void hackPokedex(ArrayList<String> array) {
        String LINES = "-------------------------------------";
        for (int i = 0; i < 100 - array.size(); i++) {
            array.add(null);
        }
        for (int i = 0; i < array.size(); i++) {
            array.set(i, "Ditto");
        }
        System.out.println(LINES);
        System.out.println("Pokedex Hacked.");
    }

    public static void erasePokedexInfo(ArrayList<String> array) {
        array.clear();
        System.out.println("Erased all information in the Pokedex.");
    }

}
