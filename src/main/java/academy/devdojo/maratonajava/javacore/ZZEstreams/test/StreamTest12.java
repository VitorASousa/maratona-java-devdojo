package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamTest12 {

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

        //  Inicio
        Map<Category, List<HQ>> categoryListMap = new HashMap<>();
        List<HQ> fantasy = new ArrayList<>();
        List<HQ> action = new ArrayList<>();
        List<HQ> drama = new ArrayList<>();

        for (HQ hq : hqs) {
            switch (hq.getCategory()) {
                case FANTASY:
                    fantasy.add(hq);
                    break;
                case ACTION:
                    action.add(hq);
                    break;
                case DRAMA:
                    drama.add(hq);
                    break;
            }
        }

        categoryListMap.put(Category.FANTASY, fantasy);
        categoryListMap.put(Category.ACTION, action);
        categoryListMap.put(Category.DRAMA, drama);

        System.out.println(categoryListMap);
        //  Fim


        //  Uma forma de refatorar o código acima 👆👆👆
        Map<Category, List<HQ>> collect = hqs.stream().collect(Collectors.groupingBy(HQ::getCategory));
        System.out.println(collect);

    }
}
