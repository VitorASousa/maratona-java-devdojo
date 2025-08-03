package academy.devdojo.maratonajava.javacore.Npolimosfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Computador;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Produto;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Tomate;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.service.CalculaoraImposto;

public class ProdutoTeste03 {
    public static void main(String[] args) {
        Produto produto1 = new Computador("Ryzen 9", 3000);
        Tomate tomate = new Tomate("Americano", 20);
        tomate.setDataDeValidade("20/02/2025");

        System.out.println(produto1.getNome());
        System.out.println(produto1.getValor());
        System.out.println(produto1.calcularImposto());
        System.out.println("-------------");
        CalculaoraImposto.imposto(tomate);
    }
}
