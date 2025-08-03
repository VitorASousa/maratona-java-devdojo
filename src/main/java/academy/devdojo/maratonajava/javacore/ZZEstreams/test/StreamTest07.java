package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.List;

public class StreamTest07 {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6);

        integers.stream()
                .reduce((x, y) -> x + y)
                .ifPresent(System.out::println);

        //  Com valor inicial
        Integer reduce = integers.stream()
                .reduce(0, (x, y) -> x + y);
        System.out.println(reduce);

        //  Method Operator
        integers.stream()
                .reduce(Integer::sum)
                .ifPresent(System.out::println);

        //  Com valor inicial & Method operator
        Integer reduceMethod = integers.stream()
                .reduce(0, Integer::sum);
        System.out.println(reduce);


        System.out.println("-------");


        Integer reduceMutiplicatio = integers.stream()
                .reduce(1, (x, y) -> x * y);
        System.out.println(reduceMutiplicatio);

        System.out.println("-------");

        //  Retornar o maior numero da lista
        integers.stream()
                .reduce((x, y) -> x > y ? x : y)
                .ifPresent(System.out::println);

        //  Retornar o maior numero da lista -> De uma maneira mais facil de entender
        integers.stream()
                .reduce(Integer::max)
                .ifPresent(System.out::println);
    }
}
