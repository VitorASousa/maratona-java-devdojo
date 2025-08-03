package academy.devdojo.maratonajava.javacore.Dconstrutores.test;


import academy.devdojo.maratonajava.javacore.Dconstrutores.domaim.Filmes;

public class FilmesTest01 {
    public static void main(String[] args) {
        Filmes filmes = new Filmes("La Casa de Papel", "Ação", 5, 4.5);
//        filmes.setNome("Game of Thrones");
//        filmes.setGenero("Ficção");
//        filmes.setTemporadas(3);


        filmes.imprime();
    }
}
