package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;

import java.util.LinkedList;
import java.util.List;

public class IteratorTest01 {
    public static void main(String[] args) {
        List<Filme> filmes = new LinkedList<>();
        filmes.add(new Filme (5L, "formula 1", 19.9, 0));
        filmes.add(new Filme (1L,"titanic", 9.5, 5));
        filmes.add(new Filme (4L,"batman", 3.2, 0));
        filmes.add(new Filme (3L,"homem aranha", 11.20, 2));
        filmes.add(new Filme (2L,"vingadores", 2.99, 0));

//        Iterator<Filme> filmeIterator = filmes.iterator();
//        while(filmeIterator.hasNext()){
//            if(filmeIterator.next().getQuantidade() == 0){
//                filmeIterator.remove();
//            }
//        }

        filmes.removeIf(filme -> filme.getQuantidade() == 0);

        System.out.println(filmes);
    }
}
