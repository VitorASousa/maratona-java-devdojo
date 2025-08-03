package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Jogador;

public class JogadorTest01 {
    public static void main(String[] args) {
        Jogador jogaodor1 = new Jogador("Neymar");
        Jogador jogaodor2 = new Jogador("Cristiano Ronaldo");
        Jogador jogaodor3 =  new Jogador("Messi");

        Jogador[] jogadores = new Jogador[]{jogaodor1, jogaodor2, jogaodor3};

        for ( Jogador jogador: jogadores){
            jogador.imprime();
        }



    }
}
