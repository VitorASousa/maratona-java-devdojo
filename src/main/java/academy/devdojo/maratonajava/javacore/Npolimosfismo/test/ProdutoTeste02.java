package academy.devdojo.maratonajava.javacore.Npolimosfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Computador;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Produto;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Tomate;

public class ProdutoTeste02 {
    public static void main(String[] args) {
        Produto produto1 = new Computador("Ryzen 9", 3000);
        Produto produto2 = new Tomate("Americano", 20);

        System.out.println(produto1.getNome());
        System.out.println(produto1.getValor());
        System.out.println(produto1.calcularImposto());
        System.out.println("-------------");
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());

    }
}
