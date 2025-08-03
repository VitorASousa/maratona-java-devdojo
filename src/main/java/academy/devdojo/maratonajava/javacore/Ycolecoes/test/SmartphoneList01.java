package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.domain.Smartphone;

import java.util.ArrayList;
import java.util.List;

public class SmartphoneList01 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("1ABC1", "IPhone");
        Smartphone s2 = new Smartphone("2ABC2", "Sansung");
        Smartphone s3 = new Smartphone("3ABC3", "Motorola");

        List<Smartphone> smartphones = new ArrayList<>(6);
        smartphones.add(s1);
        smartphones.add(s2);
        smartphones.add(s3);

        for (Smartphone smartphone : smartphones){
            System.out.println(smartphone.getMarca());
        }
        Smartphone s4 = new Smartphone("4ABC4", "Xiomi");
        smartphones.add(0, s4);

        System.out.println(smartphones.contains(s4));
        System.out.println(smartphones.indexOf(s4));
    }
}
