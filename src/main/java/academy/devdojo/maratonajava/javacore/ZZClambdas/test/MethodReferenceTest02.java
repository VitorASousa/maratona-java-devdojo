package academy.devdojo.maratonajava.javacore.ZZClambdas.test;

import academy.devdojo.maratonajava.javacore.ZZClambdas.domain.Filme;
import academy.devdojo.maratonajava.javacore.ZZClambdas.service.FilmeComparators;

import java.util.ArrayList;
import java.util.List;


//  REFERENCE TO AN INSTANCE METHOD OF A PARTICULAR OBJECT
public class MethodReferenceTest02 {
    public static void main(String[] args) {
        FilmeComparators filmeComparators = new FilmeComparators();
        List<Filme> filmeList = new ArrayList<>(List.of(
                new Filme("Inter estelar", 5),
                new Filme("O lobo de wall street", 10),
                new Filme("O grande truque", 3)

        ));
        filmeList.sort(filmeComparators::comparebleByQuantityNonStatic);
        //filmeList.sort((f1, f2) -> filmeComparators.comparebleByQuantityNonStatic(f1, f2));   COM LAMBDA
        System.out.println(filmeList);
    }
}
