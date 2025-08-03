package academy.devdojo.maratonajava.introducao;

public class Aula08ArrayMultidimensionais02 {
    public static void main(String[] args) {
        int[][] arrayInt = new int[2][2];
        for (int[] arrayBase: arrayInt){
            for (int num: arrayBase){
                System.out.println(num);
            }
        }
    }
}
