package academy.devdojo.maratonajava.javacore.Csobrecargametodos.test;

import academy.devdojo.maratonajava.javacore.Csobrecargametodos.domaim.Filmes;

public class FilmesTest01 {
    public static void main(String[] args) {
        Filmes filmes = new Filmes();
//        filmes.setNome("Game of Thrones");
//        filmes.setGenero("Ficção");
//        filmes.setTemporadas(3);

        filmes.init1("Game of thrones", "Ação", 5);
        filmes.imprime();
    }
}
