package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.Calculadora;

public class CalculadoraTest05 {
    public static void main(String... args) {
        Calculadora calculadora = new Calculadora();
        int[] nueros = {10, 20, 30, 40, 50};
        calculadora.somaArray(nueros);
        calculadora.somaVarArgs(1,2,3,4,5,6,7);
    }
}
