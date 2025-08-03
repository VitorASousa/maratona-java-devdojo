package academy.devdojo.maratonajava.javacore.Npolimosfismo.service;

import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Computador;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Produto;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim.Tomate;

public class CalculaoraImposto {

    public static void imposto(Produto produto) {
        System.out.println("Relatório do Produto");
        double imposto = produto.calcularImposto();
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Valor: " + produto.getValor());
        System.out.println("Imposto a ser pago: " + imposto);
        if (produto instanceof Tomate) {
            // Tomate tomate = (Tomate) produto;
            String dataValidade = ((Tomate) produto).getDataDeValidade();
            System.out.println(dataValidade);

        }
    }
}
