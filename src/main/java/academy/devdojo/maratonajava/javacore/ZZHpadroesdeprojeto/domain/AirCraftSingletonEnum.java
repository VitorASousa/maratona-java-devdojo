package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain;

import java.util.HashSet;
import java.util.Set;

public enum AirCraftSingletonEnum {
    INSTANCE;
    private final Set<String> avaliableSeats;

    AirCraftSingletonEnum(){
        this.avaliableSeats = new HashSet<>();
        this.avaliableSeats.add("1A");
        this.avaliableSeats.add("1B");
    }

    public boolean bookSeat(String seat){
        return avaliableSeats.remove(seat);
    }
}
