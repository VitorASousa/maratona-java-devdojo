package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays03 {
    public static void main(String[] args) {
        int[] numeros = new int[3];
        int[] numeros2 = {1, 2, 3, 4, 5};
        String[] nomes = new String[]{"Vitor", "Maria", "João", "Matheus"};

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }

        for (int j : numeros2) {
            System.out.println(j);
        }
    }
}
