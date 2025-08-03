package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;
import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.Promotion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamTest13 {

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
        Map<Promotion, List<HQ>> collect = hqs.stream().collect(Collectors.groupingBy(StreamTest13::getPromotion));

        System.out.println(collect);

        //  Map<Category, Map<Promotion, List<HQ>>

        Map<Category, Map<Promotion, List<HQ>>> collect1 = hqs.stream().collect(Collectors.groupingBy(HQ::getCategory, Collectors.groupingBy(StreamTest13::getPromotion)));

        System.out.println(collect1);


    }

    private static Promotion getPromotion(HQ price) {
        return price.getPrice() < 6 ? Promotion.UNDER_PROMOTION : Promotion.NORMAL_PRICE;
    }
}
