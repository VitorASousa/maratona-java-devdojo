package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais02 {
    public static void main(String[] args) {
         // idade < 15 categoria infantil
        // idade >= && idade < 18 categoria juvenil
        // idade >= 18 categoria adulto

        int idade = 8;
        String categoria = "";

        if (idade < 15){
            categoria = " Categoraia infantil";
        } else if (idade < 18) {
            categoria = "Categoraia juvenil";
        } else{
            categoria = "Categoraia adulta";
        }

        System.out.println(categoria);
    }
}
