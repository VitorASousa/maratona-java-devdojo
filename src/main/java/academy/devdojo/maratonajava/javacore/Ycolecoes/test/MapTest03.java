package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Consumidor;
import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapTest03 {
    public static void main(String[] args) {
        Consumidor consumidor01 = new Consumidor("Vitor");
        Consumidor consumidor02 = new Consumidor("Willina DevDojo");

        Filme filme1 = new Filme(5L, "formula 1", 19.9);
        Filme filme2 = new Filme(1L, "titanic", 9.5);
        Filme filme3 = new Filme(4L, "batman", 3.2);
        Filme filme4 = new Filme(3L, "homem aranha", 11.20);
        Filme filme5 = new Filme(2L, "vingadores", 2.99);

        List<Filme> filmeConsumidor1 = List.of(filme1, filme2, filme3);
        List<Filme> filmeConsumidor2 = List.of(filme1, filme4, filme5);
        Map<Consumidor, List<Filme>> consumidorFilme = new HashMap<>();
        consumidorFilme.put(consumidor01, filmeConsumidor1);
        consumidorFilme.put(consumidor02, filmeConsumidor2);

        for (Map.Entry<Consumidor, List<Filme>> entry : consumidorFilme.entrySet()){

            System.out.println("Consumidor - "+entry.getKey().getNome());
            System.out.println("---Filmes---");
            for (Filme filme : entry.getValue()){
                System.out.println(filme.getNome()
                );
            }

        }



    }
}
