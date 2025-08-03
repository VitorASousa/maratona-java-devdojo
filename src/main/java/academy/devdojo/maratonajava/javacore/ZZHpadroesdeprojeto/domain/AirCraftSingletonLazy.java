package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain;

import java.util.HashSet;
import java.util.Set;

public class AirCraftSingletonLazy {
    //  Eager initialization
    private static AirCraftSingletonLazy INSTANCE;
    private final String name;
    private final Set<String> avaliableSeats = new HashSet<>();
    {
        avaliableSeats.add("1A");
        avaliableSeats.add("1B");
    }

    private AirCraftSingletonLazy(String name) {
        this.name = name;
    }

    public static AirCraftSingletonLazy getInstance() {
        if (INSTANCE == null){
            synchronized (AirCraftSingletonLazy.class){
                if (INSTANCE == null){
                    INSTANCE = new AirCraftSingletonLazy("BOING-007");
                }
            }
        }
        return INSTANCE;
    }

    public boolean bookSeat(String seat){
        return avaliableSeats.remove(seat);
    }
}
