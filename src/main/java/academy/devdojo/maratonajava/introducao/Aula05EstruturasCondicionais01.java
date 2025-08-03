package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais01 {

    public static void main(String[] args) {

        int idade = 10;
        boolean isAltorizadoComprarBebida = idade >= 18;

        if (isAltorizadoComprarBebida) {
            System.out.println("Altorizado a comprar bebida alcólica");
        } else{
            System.out.println("Não autorizado a comprar bebida");
        }
    }
}


