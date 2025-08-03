package academy.devdojo.maratonajava.javacore.Qstiring.test;

public class StringBuilderTest01 {
    public static void main(String[] args) {
        String nome = "Vitor Alves";
        nome.concat(" DevDojo");
        System.out.println(nome);
        StringBuilder sb = new StringBuilder("Vitor Alves");
        System.out.println(sb);
    }
}
