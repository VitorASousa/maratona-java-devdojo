package academy.devdojo.maratonajava.javacore.Eblocosinicialisacao.test;

import academy.devdojo.maratonajava.javacore.Eblocosinicialisacao.domaim.Filme;

public class FilmeTest01 {
    public static void main(String[] args) {
        Filme filme = new Filme("Game of thrones");
        System.out.println(filme.getEpsodios());


        for (int epsodio : filme.getEpsodios()) {
            System.out.print(epsodio + " ");
        }

    }
}
