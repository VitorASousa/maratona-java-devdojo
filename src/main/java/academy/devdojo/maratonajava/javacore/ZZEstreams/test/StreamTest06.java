package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.ArrayList;
import java.util.List;

public class StreamTest06 {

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

        System.out.println(hqs.stream().anyMatch(hq -> hq.getPrice() > 8));
        System.out.println(hqs.stream().allMatch(hq -> hq.getPrice() > 0));
        System.out.println(hqs.stream().noneMatch(hq -> hq.getPrice() < 0));

        hqs.stream()
                .filter(hq -> hq.getPrice() > 3)
                .findAny()
                .ifPresent(System.out::println);

        hqs.stream()
                .filter(hq -> hq.getPrice() > 3)
                .findFirst()
                .ifPresent(System.out::println);


    }
}
