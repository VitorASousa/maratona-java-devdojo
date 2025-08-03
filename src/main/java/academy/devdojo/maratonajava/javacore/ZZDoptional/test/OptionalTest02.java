package academy.devdojo.maratonajava.javacore.ZZDoptional.test;

import academy.devdojo.maratonajava.javacore.ZZDoptional.domain.Filme;
import academy.devdojo.maratonajava.javacore.ZZDoptional.repositorio.FilmeReposiry;

import java.util.Optional;

public class OptionalTest02 {
    public static void main(String[] args) {
        Optional<Filme> filmeByTitle = FilmeReposiry.findByTitle("Vingadores");
        System.out.println(filmeByTitle);
        filmeByTitle.ifPresent(filme -> filme.setTitle("Vingadores Utimato"));
        System.out.println(filmeByTitle);

        System.out.println("-----");
        Filme filmeById = FilmeReposiry.findById(3).orElseThrow(IllegalArgumentException::new);
        System.out.println(filmeById);

        System.out.println("-----");
        Filme newFilme = FilmeReposiry.findByTitle("Como treinar seu dragão")
                .orElseGet(() -> new Filme(4, "Como treinar seu dragão", 90));
        System.out.println(newFilme);


    }
}
