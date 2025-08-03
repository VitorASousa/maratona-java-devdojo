package academy.devdojo.maratonajava.javacore.ZZBcomportamento.test;

import academy.devdojo.maratonajava.javacore.ZZBcomportamento.domain.Car;

import java.util.ArrayList;
import java.util.List;

public class ComportamentoPorParametroTest01 {
    private static List<Car> carList = List.of(new Car("gray", 2011), new Car("black", 2022), new Car("red", 1998));

    public static void main(String[] args) {
        System.out.println(filterGreyCar(carList));
        System.out.println(filterCarByColor(carList, "red"));
        System.out.println(filterCarByYearBefore(carList, 2015));
    }



    private static List<Car> filterGreyCar(List<Car> cars){
        List<Car> grayCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getColor().equals("gray")){
                grayCars.add(car);
            }
        }

        return grayCars;
    }

    private static List<Car> filterCarByColor(List<Car> cars, String color){
        List<Car> grayCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getColor().equals(color)){
                grayCars.add(car);
            }
        }

        return grayCars;
    }

    private static List<Car> filterCarByYearBefore(List<Car> cars, int year){
        List<Car> grayCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getYear() < year){
                grayCars.add(car);
            }
        }

        return grayCars;
    }


}
