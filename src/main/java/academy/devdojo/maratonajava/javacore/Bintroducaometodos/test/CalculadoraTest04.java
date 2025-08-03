package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.Calculadora;

public class CalculadoraTest04 {
    public static void main(String[] args) {
        int a = 1;
        int b = 4;

        Calculadora calculadora = new Calculadora();
        calculadora.alteraDoisNumeros(a, b);
        System.out.println(a);
        System.out.println(b);
    }
}
