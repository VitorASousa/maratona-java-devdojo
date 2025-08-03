package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Jogador;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Time;

public class JogadorTest03 {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("Neymar jr");
        Jogador jogador2 = new Jogador("Ronaldinho");
        Jogador jogador3 = new Jogador("Vini Jr");
        Time time = new Time("Brazileira");
        Jogador[] jogadores = {jogador1, jogador2, jogador3};

        time.setJogadores(jogadores);
        System.out.println("--- Jogadores ---");
        for (Jogador jogador : jogadores) {
            jogador.setTime(new Time("Corinthias"));
            jogador.imprime();
        }

        System.out.println("--- Seleção ---");
        time.imprimir();

    }
}
