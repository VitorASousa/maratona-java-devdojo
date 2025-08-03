package academy.devdojo.maratonajava.javacore.ZZBcomportamento.test;

import academy.devdojo.maratonajava.javacore.ZZBcomportamento.domain.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ComportamentoPorParametroTest03 {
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
        List<Integer> nums = List.of(1,2,3,4,5,6,7,8,9,10);


        System.out.println(grayCars);
        System.out.println(carsByYearsBefore);
        System.out.println(filter(nums, num -> num % 2 != 0));
    }
    private static <T> List<T> filter(List<T> list, Predicate<T> predicate){
        List<T> filteredList = new ArrayList<>();
        for (T e : list){
            if (predicate.test(e)){
                filteredList.add(e);
            }
        }
        return filteredList;
    }
}
