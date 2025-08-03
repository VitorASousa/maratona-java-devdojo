package academy.devdojo.maratonajava.javacore.Rdatas.test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class LocalDateTimeTest01 {
    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.now();
        LocalTime time = LocalTime.of(14,34,23);
        LocalDate date = LocalDate.of(2007, Month.MAY, 14);
        System.out.println(dateTime);
        System.out.println(time);
        System.out.println(date);
        LocalDateTime ldt1 = date.atTime(time);
        System.out.println(ldt1);
    }
}
