package academy.devdojo.maratonajava.javacore.Uregex.test;

public class ScannerTerst01 {
    public static void main(String[] args) {
        String texto = "Vitor, Leia, Marcio, true, 200";
        String[] nomes = texto.split(",");
        for (String nome : nomes) {
            System.out.println(nome.trim());
        }


    }
}
