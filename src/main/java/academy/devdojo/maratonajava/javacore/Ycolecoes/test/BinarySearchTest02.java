package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinarySearchTest02 {
    public static void main(String[] args) {
        List<Filme> filmes = new ArrayList<>(6);
        filmes.add(new Filme (5L, "formula 1", 19.9));
        filmes.add(new Filme (1L,"titanic", 9.5));
        filmes.add(new Filme (4L,"batman", 3.2));
        filmes.add(new Filme (3L,"homem aranha", 11.20));
        filmes.add(new Filme (2L,"vingadores", 2.99));
        Collections.sort(filmes);
        for (Filme filme : filmes) {
            System.out.println(filme);
        }

        Filme movieToSearch = new Filme(3L,"homem aranha", 11.20);
        System.out.println(Collections.binarySearch(filmes, movieToSearch));

    }
}


