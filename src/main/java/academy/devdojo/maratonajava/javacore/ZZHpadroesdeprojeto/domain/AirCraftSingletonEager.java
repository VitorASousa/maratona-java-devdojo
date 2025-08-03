package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain;

import java.util.HashSet;
import java.util.Set;

public class AirCraftSingletonEager {
    //  Eager initialization
    private static final AirCraftSingletonEager INSTANCE = new AirCraftSingletonEager("BOING-007");
    private final String name;
    private final Set<String> avaliableSeats = new HashSet<>();
    {
        avaliableSeats.add("1A");
        avaliableSeats.add("1B");
    }

    private AirCraftSingletonEager(String name) {
        this.name = name;
    }

    public static AirCraftSingletonEager getInstance() {
        return INSTANCE;
    }

    public boolean bookSeat(String seat){
        return avaliableSeats.remove(seat);
    }
}
