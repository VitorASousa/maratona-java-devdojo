package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.ArrayList;
import java.util.List;

public class ListTest01 {
    public static void main(String[] args) {
        // O tamnho de uma Lista é pre definido como 16 mas quando passamos desse número o valor dobra
        List<String> nomes = new ArrayList<>(16); //1.5
        List<String> nomes2 = new ArrayList<>(16); //1.5
        nomes.add("Vitor");
        nomes.add("DevDojo Academy");
        nomes2.add("Alves");
        nomes2.add("Virado no Jiraya");

        nomes.addAll(nomes2);

        for (String nome : nomes){
            System.out.println(nome);
        }

        System.out.println("------------");

        for (int i = 0; i < nomes.size(); i++){
            System.out.println(nomes.get(i));
        }
    }
}
