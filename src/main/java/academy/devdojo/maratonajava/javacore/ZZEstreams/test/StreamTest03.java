package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

//  1. Order by title
//  2. Retrive the first 3 titles HQ's with price less than 4

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamTest03 {
    private static List<HQ> hqs = new ArrayList<>(List.of(
            new HQ("Batman", 8.99),
            new HQ("Homem Arranha", 3.99),
            new HQ("Super-Man", 5.99),
            new HQ("X-Men", 2.99),
            new HQ("Quarteto Fantastico", 5.99),
            new HQ("Deadpool", 1.99),
            new HQ("Watchmen", 4.00)
    ));

    public static void main(String[] args) {

        Stream<HQ> stream = hqs.stream();
        hqs.stream().forEach(System.out::println);   // .forEach(hq -> System.out.println(hq));

        long count1 = stream
                .filter(hq -> hq.getPrice() <= 4)
                .count();
        System.out.println(count1);

        long count2 = hqs.stream()
                .distinct()
                .filter(hq -> hq.getPrice() <= 4)
                .count();
        System.out.println(count2);

    }
}
