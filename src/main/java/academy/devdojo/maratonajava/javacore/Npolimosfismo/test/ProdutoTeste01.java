package academy.devdojo.maratonajava.javacore.Npolimosfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Computador;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Televisao;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Tomate;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.service.CalculaoraImposto;

public class ProdutoTeste01 {
    public static void main(String[] args) {
        Computador computador = new Computador("NUC10i7", 11000);
        Tomate tomate = new Tomate("Tomamate Siciliano", 10);
        Televisao tv = new Televisao("Sansung 50\" ", 5000);
        CalculaoraImposto.imposto(computador);
        System.out.println("--------------");
        CalculaoraImposto.imposto(tomate);
        System.out.println("--------------");
        CalculaoraImposto.imposto(tv);
    }
}
