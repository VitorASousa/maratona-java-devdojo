package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListSortTest01 {
    public static void main(String[] args) {
        List<String> filmes = new ArrayList<>(6);
        filmes.add("formula 1");
        filmes.add("titanic");
        filmes.add("batman");
        filmes.add("homem aranha");
        filmes.add("vingadores");
        Collections.sort(filmes);

        List<Double> valores = new ArrayList<>();
        valores.add(100.27);
        valores.add(23D);
        valores.add(23.45);
        valores.add(77.77);

        for (String filme : filmes) {
            System.out.println(filme);
        }

        Filme movie = new Filme(null, null, 0);
    }
}
