package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.test;

import academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain.AirCraftSingletonLazy;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class AirCraftSingletonLazyTest01 {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        bookSeat("1A");
        bookSeat("1A");
        Constructor<AirCraftSingletonLazy> declaredConstructor = AirCraftSingletonLazy.class.getDeclaredConstructor(String.class);
        declaredConstructor.setAccessible(true);
        AirCraftSingletonLazy airCraftSingletonLazy = declaredConstructor.newInstance("BOING-007");
        System.out.println(airCraftSingletonLazy);

    }

    private static void bookSeat(String seat){
        System.out.println(AirCraftSingletonLazy.getInstance());
        AirCraftSingletonLazy airCraftSingletonLazy = AirCraftSingletonLazy.getInstance();
        System.out.println(airCraftSingletonLazy.bookSeat(seat));
    }
}
