package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import java.util.Scanner;

public class LeituraDoTeclado01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite seu nome abaixo");
        String nome = entrada.nextLine();
        System.out.println(nome);

        System.out.println("Digite sua idade abaixo");
        int idade = entrada.nextInt();
        System.out.println(idade);

        System.out.println("Digite seu sexo sendo\nM: masculino \nF: feminino");
        char sexo = entrada.next().charAt(0);
        System.out.println(sexo);


    }
}
