package academy.devdojo.maratonajava.javacore.Sformatacao.test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTimeFormatterTest01 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        String s1 = date.format(DateTimeFormatter.BASIC_ISO_DATE);
        String s2 = date.format(DateTimeFormatter.ISO_DATE);
        String s3 = date.format(DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        LocalDate parse1 = LocalDate.parse("20250130", DateTimeFormatter.BASIC_ISO_DATE);
        LocalDate parse2 = LocalDate.parse("2025-01-30",DateTimeFormatter.ISO_DATE);
        LocalDate parse3 = LocalDate.parse("2025-01-30", DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.println(parse1);
        System.out.println(parse2);
        System.out.println(parse3);

        LocalDateTime now = LocalDateTime.now();
        String s4 = now.format(DateTimeFormatter.ISO_DATE_TIME);
        System.out.println(s4);
        LocalDateTime parse4 = LocalDateTime.parse("2025-01-30T15:25:40.0499305", DateTimeFormatter.ISO_DATE_TIME);
        System.out.println(parse4);
        // BR dd/MM/yyyy
        // US MM/dd/yyyy
        // JP yyyy/MM/dd

        DateTimeFormatter formatterBR = DateTimeFormatter.ofPattern("dd/MMMM/yyyy");
        String formatBR = date.format(formatterBR);
        System.out.println(formatBR);
        LocalDate parseBR = LocalDate.parse("30/janeiro/2025", formatterBR);
        System.out.println(parseBR);

        DateTimeFormatter formatterUS = DateTimeFormatter.ofPattern("MMMM/dd/yyyy");
        String formatUS = LocalDate.now().format(formatterUS);
        System.out.println(formatUS);
        LocalDate parseUS = LocalDate.parse("janeiro/30/2025", formatterUS);
        System.out.println(parseUS);





    }
}
