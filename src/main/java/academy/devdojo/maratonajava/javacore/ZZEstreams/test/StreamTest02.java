package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

//  1. Order by title
//  2. Retrive the first 3 titles HQ's with price less than 4

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTest02 {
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

        List<String> titles = hqs.stream()
                .sorted(Comparator.comparing(HQ::getPrice))  //sorted(Comparator.comparing(HQ -> HQ.getTitle()))
                .filter(hq -> hq.getPrice() <= 4)
                .limit(4)
                .map(HQ::getTitle)   //map(hq -> hq.getTitle())
                .collect(Collectors.toList());


        System.out.println(hqs);
        System.out.println(titles);
    }
}
