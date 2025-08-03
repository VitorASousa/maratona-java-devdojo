package academy.devdojo.maratonajava.javacore.ZZDoptional.repositorio;

import academy.devdojo.maratonajava.javacore.ZZDoptional.domain.Filme;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class FilmeReposiry {
    private static List<Filme> filmes = List.of(
            new Filme(1, "O Poderoso Chefão", 125),
            new Filme(2, "Vingadores", 100),
            new Filme(3, "Bee Movie", 80)
    );

    private static Optional<Filme> findBy(Predicate<Filme> predicate){
        Filme found = null;
        for (Filme filme : filmes){
            if (predicate.test(filme)){
                found = filme;
            }
        }
        return Optional.ofNullable(found);
    }

    public static Optional<Filme> findByTitle(String title){
      return findBy(filme -> filme.getTitle().equals(title));
    }

    public static Optional<Filme> findById(Integer id){
        return findBy(filme -> filme.getId().equals(id));
    }

}
