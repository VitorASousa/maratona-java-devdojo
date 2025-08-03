package academy.devdojo.maratonajava.javacore.ZZClambdas.service;

import academy.devdojo.maratonajava.javacore.ZZClambdas.domain.Filme;

public class FilmeComparators {

    public static int comparebleByTitle(Filme f1, Filme f2) {
        return f1.getTitle().compareTo(f2.getTitle());
    }

    public static int comparebleByQuantity(Filme f1, Filme f2) {
        return Integer.compare(f1.getQuantity(), f2.getQuantity());
    }

    public int comparebleByQuantityNonStatic(Filme f1, Filme f2) {
        return Integer.compare(f1.getQuantity(), f2.getQuantity());
    }
}
