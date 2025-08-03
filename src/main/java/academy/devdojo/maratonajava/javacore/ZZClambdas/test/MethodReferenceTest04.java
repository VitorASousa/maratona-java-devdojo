package academy.devdojo.maratonajava.javacore.ZZClambdas.test;

import academy.devdojo.maratonajava.javacore.ZZClambdas.domain.Filme;
import academy.devdojo.maratonajava.javacore.ZZClambdas.service.FilmeComparators;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class MethodReferenceTest04 {
    public static void main(String[] args) {
        Supplier<FilmeComparators> newFilmeComparators = FilmeComparators::new;
        FilmeComparators filmeComparators = newFilmeComparators.get();

        List<Filme> filmeList = new ArrayList<>(List.of(
                new Filme("Inter estelar", 5),
                new Filme("O lobo de wall street", 10),
                new Filme("O grande truque", 3)

        ));
        filmeList.sort(filmeComparators::comparebleByQuantityNonStatic);
        System.out.println(filmeList);

        BiFunction<String, Integer, Filme> filmeBiFunction = Filme::new;
        // BiFunction<String, Integer, Filme> filmeBiFunction2 = (title, quantity) -> new Filme(title, quantity);   COM O USO DE LAMBDA
        System.out.println(filmeBiFunction.apply("O poderoso chefão", 38));

    }
}
