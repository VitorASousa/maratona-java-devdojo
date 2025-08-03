package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain;

import java.util.HashSet;
import java.util.Set;

public class AirCraft {
    private final Set<String> avaliableSeats = new HashSet<>();
    private final String name;
    {
        avaliableSeats.add("1A");
        avaliableSeats.add("1B");
    }

    public AirCraft(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean bookSeat(String seat){
        return avaliableSeats.remove(seat);
    }
}
