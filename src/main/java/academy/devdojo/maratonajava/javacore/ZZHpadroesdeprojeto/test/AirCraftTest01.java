package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.test;

import academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain.AirCraft;

public class AirCraftTest01 {
    public static void main(String[] args) {
        bookSeat("1A");
        bookSeat("1A");
    }



    private static void bookSeat(String seat){
        AirCraft airCraft = new AirCraft("BOING-007");
        System.out.println(airCraft.bookSeat(seat));
    }
}
