package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;
import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Smartphone;

import java.util.*;

class SmartphoneMarcaComparator implements Comparator<Smartphone> {

    @Override
    public int compare(Smartphone o1, Smartphone o2) {
        return o1.getMarca().compareTo(o2.getMarca());
    }
}

class FilmePrecoComparator implements Comparator<Filme> {

    @Override
    public int compare(Filme o1, Filme o2) {
        return Double.compare(o1.getPreco(), o2.getPreco());
    }
}

public class NavigableSetTest01 {
    public static void main(String[] args) {
        NavigableSet<Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator());
        Smartphone smartphone = new Smartphone("123", "Nokia");
        set.add(smartphone);
        System.out.println(set);

        NavigableSet<Filme> filmes = new TreeSet<>(new FilmePrecoComparator());
        filmes.add(new Filme (5L, "formula 1", 19.9, 0));
        filmes.add(new Filme (1L,"titanic", 9.5, 5));
        filmes.add(new Filme (4L,"batman", 3.2, 0));
        filmes.add(new Filme (3L,"homem aranha", 11.20, 2));
        filmes.add(new Filme (2L,"vingadores", 2.99, 0));
        for (Filme filme : filmes) {
            System.out.println(filme);
        }

        Filme covilDeViloes = new Filme(4L, "covil de vilões", 3.2, 0);

        // lower <
        // floor <=
        // higher >
        // ceiling >=

        System.out.println("-----");
        System.out.println(filmes.lower(covilDeViloes));
        System.out.println(filmes.floor(covilDeViloes));
        System.out.println(filmes.higher(covilDeViloes));
        System.out.println(filmes.ceiling(covilDeViloes));

        System.out.println("-----");
        System.out.println(filmes.size());
        System.out.println(filmes.pollFirst());
        System.out.println(filmes.pollLast());

    }
}
