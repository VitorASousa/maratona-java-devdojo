package academy.devdojo.maratonajava.javacore.ZZBcomportamento.test;

import academy.devdojo.maratonajava.javacore.ZZBcomportamento.domain.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ComportamentoPorParametroTest02 {
    private static List<Car> carList = List.of(new Car("gray", 2011), new Car("black", 2022), new Car("red", 1998));

    public static void main(String[] args) {
//        List<Car> grayCars = filter(carList, new CarPredicate() {
//            @Override
//            public boolean test(Car car) {
//                return car.getColor().equals("gray");
//            }
//        });

        List<Car> grayCars = filter(carList, car -> car.getColor().equals("gray"));
        List<Car> carsByYearsBefore = filter(carList, car -> car.getYear() < 2015);

        System.out.println(grayCars);
        System.out.println(carsByYearsBefore);
    }
    private static List<Car> filter(List<Car> cars, Predicate<Car> carPredicate){
        List<Car> filteredCar = new ArrayList<>();
        for (Car car : cars) {
            if (carPredicate.test(car)){
                filteredCar.add(car);
            }
        }

        return filteredCar;
    }
}
