package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest02 {
    public static void main(String[] args) {

        Queue<Filme> filmes = new PriorityQueue<>(new FilmePrecoComparator().reversed());
        filmes.add(new Filme (5L, "formula 1", 19.9, 0));
        filmes.add(new Filme (1L,"titanic", 9.5, 5));
        filmes.add(new Filme (4L,"batman", 3.2, 0));
        filmes.add(new Filme (3L,"homem aranha", 11.20, 2));
        filmes.add(new Filme (2L,"vingadores", 2.99, 0));

        while (!filmes.isEmpty()){
            System.out.println(filmes.poll());
        }
    }
}
