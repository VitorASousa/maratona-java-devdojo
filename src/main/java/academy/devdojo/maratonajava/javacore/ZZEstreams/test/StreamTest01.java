package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

//  1. Order by title
//  2. Retrive the first 3 titles HQ's with price less than 4

import academy.devdojo.maratonajava.javacore.ZZEstreams.domain.HQ;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamTest01 {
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

        hqs.sort(Comparator.comparing(HQ::getTitle));
        List<String> titles = new ArrayList<>();
        for (HQ hq : hqs) {
            if (hq.getPrice() <= 4){
                titles.add(hq.getTitle());
            }
            if (titles.size() >= 3){
                break;
            }
        }

        System.out.println(hqs);
        System.out.println(titles);
    }


}
