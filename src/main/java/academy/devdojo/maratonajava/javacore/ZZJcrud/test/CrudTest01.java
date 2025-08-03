package academy.devdojo.maratonajava.javacore.ZZJcrud.test;

import academy.devdojo.maratonajava.javacore.ZZJcrud.service.AnimeService;
import academy.devdojo.maratonajava.javacore.ZZJcrud.service.ProducerService;

import java.util.Scanner;

public class CrudTest01 {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int op = 0;
        while (true) {
            menu();
            op = Integer.parseInt(SCANNER.next());
            if (op == 0) break;
            switch (op){
                case 1 -> {
                    while (op != 0){
                        producerMenu();
                        op = Integer.parseInt(SCANNER.next());
                        if (op == 0) continue;
                        ProducerService.menu(op);
                    }

                }
                case 2 -> {
                    while (op != 0){
                        animeMenu();
                        op = Integer.parseInt(SCANNER.next());
                        if (op == 0) continue;
                        AnimeService.menu(op);
                    }
                }
                default -> throw new IllegalStateException("Unexpected value: " + op);
            }


        }

    }

    private static void menu(){
        System.out.println("Type the number for operation");
        System.out.println("1. Producer");
        System.out.println("2. Anime");
        System.out.println("0. Exit");
    }

    private static void producerMenu() {
        System.out.println("Type the number for operation");
        System.out.println("1. Save producer");
        System.out.println("2. Search for producer");
        System.out.println("3. Update producer");
        System.out.println("4. Delete producer by Id");
        System.out.println("0. Go Back");
    }

    private static void animeMenu() {
        System.out.println("Type the number for operation");
        System.out.println("1. Save anime");
        System.out.println("2. Search for anime");
        System.out.println("3. Update anime");
        System.out.println("4. Delete anime by Id");
        System.out.println("0. Go Back");
    }
}
