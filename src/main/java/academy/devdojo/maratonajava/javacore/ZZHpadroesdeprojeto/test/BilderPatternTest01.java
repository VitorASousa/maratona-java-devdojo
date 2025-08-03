package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.test;

import academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain.Person;

public class BilderPatternTest01 {
    public static void main(String[] args) {
        Person build =  Person.PersonBuilder
                .builder()
                .firstName("Vitor")
                .lastName("Sousa")
                .userName("Vitor Alves")
                .email("vitor@gmail")
                .build();

        System.out.println(build);
    }
}
