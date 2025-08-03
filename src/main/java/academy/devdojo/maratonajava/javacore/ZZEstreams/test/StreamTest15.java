package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;
import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.Promotion;

import java.util.*;
import java.util.stream.Collectors;

public class StreamTest15 {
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
        Map<Category, DoubleSummaryStatistics> collect = hqs.stream().collect(Collectors.groupingBy(HQ::getCategory, Collectors.summarizingDouble(HQ::getPrice)));
        System.out.println(collect);

        //  Map<Category, List<Promotion>>
        Map<Category, Set<Promotion>> collect1 = hqs.stream().collect(Collectors.groupingBy(
                HQ::getCategory,
                Collectors.mapping(StreamTest15::getPromotion, Collectors.toSet())
        ));
        System.out.println(collect1);

        Map<Category, LinkedHashSet<Promotion>> collect2 = hqs.stream().collect(Collectors.groupingBy(
                HQ::getCategory,
                Collectors.mapping(StreamTest15::getPromotion, Collectors.toCollection(LinkedHashSet::new))
        ));
        System.out.println(collect2);
    }

    private static Promotion getPromotion(HQ hq) {
        return hq.getPrice() < 6 ? Promotion.UNDER_PROMOTION : Promotion.NORMAL_PRICE;
    }
}

