package academy.devdojo.maratonajava.javacore.Qstiring.test;

public class StringTest01 {
    public static void main(String[] args) {
        String nome = "Vitor"; //String constant pool
        String nome2 = "Vitor";
        String nome3 = new String("Vitor"); // 1 variavel referência, 2 objeto do tipo string, 3 uma string no pool de string
        nome = nome.concat(" Alves"); // nome += " Alves"
        System.out.println(nome == nome2);
        System.out.println(nome3 == nome);
        System.out.println(nome2 == nome3.intern());
    }
}
