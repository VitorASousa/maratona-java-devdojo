package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTest09 {
    public static void main(String[] args) {
        IntStream.rangeClosed(1, 50)
                .filter(num -> num % 2 == 0)
                .forEach(num -> System.out.print(num + " "));
        System.out.println();

        IntStream.range(1, 50)
                .filter(num -> num % 2 == 0)
                .forEach(num -> System.out.print(num + " "));
        System.out.println();

        Stream.of("I'm", "Studend", "of", "Dev", "Dojo", "Acadamy")
                .map(String::toUpperCase)
                .forEach(string -> System.out.print(string + " "));
        System.out.println();

        int[] num = {1, 2, 3, 4, 5};
        Arrays.stream(num)
                .average()
                .ifPresent(System.out::println);

        try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {
            lines.filter(line -> line.contains("Java"))
                    .forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
