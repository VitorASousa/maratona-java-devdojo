package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamTest14 {

    private static List<HQ> hqs = new ArrayList<>(List.of(
            new HQ("Batman", 8.99, Category.FANTASY),
            new HQ("Homem Arranha", 3.99, Category.FANTASY),
            new HQ("Super-Man", 5.99, Category.ACTION),
            new HQ("X-Men", 2.99, Category.FANTASY),
            new HQ("Quarteto Fantastico", 5.99, Category.ACTION),
            new HQ("Deadpool", 1.99, Category.DRAMA),
            new HQ("Watchmen", 4.00, Category.DRAMA)
    ));

    public static void main(String[] args) {
        Map<Category, Long> collect1 = hqs.stream().collect(Collectors.groupingBy(HQ::getCategory, Collectors.counting()));
        System.out.println(collect1);

        Map<Category, Optional<HQ>> collect2 = hqs.stream()
                .collect(Collectors.groupingBy(HQ::getCategory,
                        Collectors.maxBy(Comparator.comparing(HQ::getPrice))));
        System.out.println(collect2);

        Map<Category, HQ> collect3 = hqs.stream().collect(Collectors.groupingBy(HQ::getCategory,
                Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(HQ::getPrice)), Optional::get)));
        System.out.println(collect3);

        Map<Category, HQ> collect4 = hqs.stream().collect(Collectors.toMap(HQ::getCategory,
                Function.identity(), BinaryOperator.maxBy(Comparator.comparing(HQ::getPrice))));
        System.out.println(collect4);

    }
}
