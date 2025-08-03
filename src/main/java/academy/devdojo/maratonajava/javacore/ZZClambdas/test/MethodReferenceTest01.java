package academy.devdojo.maratonajava.javacore.ZZClambdas.test;

import academy.devdojo.maratonajava.javacore.ZZClambdas.domain.Filme;
import academy.devdojo.maratonajava.javacore.ZZClambdas.service.FilmeComparators;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MethodReferenceTest01 {
    public static void main(String[] args) {
        List<Filme> filmeList = new ArrayList<>(List.of(
                new Filme("Inter estelar", 5),
                new Filme("O lobo de wall street", 10),
                new Filme("O grande truque", 3)

        ));


        //Collections.sort(filmeList, (f1, f2) -> f1.getTitle().compareTo(f2.getTitle()));
        Collections.sort(filmeList, FilmeComparators::comparebleByTitle);
        System.out.println(filmeList);
        System.out.println("---------");
        Collections.sort(filmeList, FilmeComparators::comparebleByQuantity);
        System.out.println(filmeList);

    }
}
