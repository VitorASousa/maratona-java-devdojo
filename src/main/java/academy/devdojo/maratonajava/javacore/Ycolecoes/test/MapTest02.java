package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Consumidor;
import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Filme;

import java.util.HashMap;
import java.util.Map;

public class MapTest02 {
    public static void main(String[] args) {
        Consumidor consumidor01 = new Consumidor("Vitor");
        Consumidor consumidor02 = new Consumidor("Willina DevDojo");

        Filme filme1 = new Filme(5L, "formula 1", 19.9);
        Filme filme2 = new Filme(1L, "titanic", 9.5);
        Filme filme3 = new Filme(4L, "batman", 3.2);
        Filme filme4 = new Filme(3L, "homem aranha", 11.20);
        Filme filme5 = new Filme(2L, "vingadores", 2.99);

        Map<Consumidor, Filme> consumidorFilme = new HashMap<>();
        consumidorFilme.put(consumidor01, filme1);
        consumidorFilme.put(consumidor02, filme4);

        for (Map.Entry<Consumidor, Filme> entry : consumidorFilme.entrySet()) {
            System.out.println(entry.getKey().getNome() + " - " + entry.getValue());
        }

    }
}
