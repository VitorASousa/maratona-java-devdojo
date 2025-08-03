package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTest11 {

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
        System.out.println(hqs.size());
        System.out.println(hqs.stream().count());
        System.out.println(hqs.stream().collect(Collectors.counting()));

        hqs.stream().max(Comparator.comparing(HQ::getPrice)).ifPresent(sting -> System.out.println("Title: " + sting.getTitle() + " Price: " + sting.getPrice()));

        hqs.stream().collect(Collectors.maxBy(Comparator.comparing(HQ::getPrice))).ifPresent(System.out::println);

        System.out.println(hqs.stream().mapToDouble(HQ::getPrice).sum());
        System.out.println(hqs.stream().collect(Collectors.summarizingDouble(HQ::getPrice)).getSum());

        hqs.stream().mapToDouble(HQ::getPrice).average().ifPresent(string -> System.out.printf("%.2f%n", string));
        System.out.println(hqs.stream().collect(Collectors.averagingDouble(HQ::getPrice)));

        DoubleSummaryStatistics collectPrices = hqs.stream().collect(Collectors.summarizingDouble(HQ::getPrice));
        System.out.println(collectPrices);

        String collectTitles = hqs.stream().map(HQ::getTitle).collect(Collectors.joining(", "));
        System.out.println(collectTitles);
    }
}
