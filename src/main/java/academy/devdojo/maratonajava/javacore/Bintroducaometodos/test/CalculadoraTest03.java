package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.Calculadora;

public class CalculadoraTest03 {
    public static void main(String[] args) {
        Calculadora calculadoraDivide = new Calculadora();
       int resultado = (int) calculadoraDivide.divideDoisnumeros(7, 2);
        System.out.println(resultado);

        Calculadora calculadoraImprimirDivisao = new Calculadora();
        calculadoraImprimirDivisao.imprimindoDivisaoDeDoisNumeros(4, 2);
    }
}
