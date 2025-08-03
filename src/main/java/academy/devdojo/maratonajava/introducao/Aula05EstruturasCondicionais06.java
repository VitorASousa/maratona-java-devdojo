package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais06 {
    public static void main(String[] args) {
        //Dados os valores de 1 a 7, imprima se é dia útil ou fim de semana
        //Considerando 1 caomo domingo

        byte dia = 5;

        //char, int, byte, short, enum, String
        switch (dia) {

            default:
                System.out.println("Opção invalida");
                break;
            case 1:
                System.out.println("Domingo - Fim de semana");

                break;
            case 2:
                System.out.println("Segunda - Dia útil");
                break;
            case 3:
                System.out.println("Terça - Dia útil");
                break;
            case 4:
                System.out.println("Quarta - Dia útil");
                break;
            case 5:
                System.out.println("Quinta - Dia útil");
                break;
            case 6:
                System.out.println("Sexta - Dia útil");
                break;
            case 7:
                System.out.println("Sábado - Fim de semana");
                break;
        }
    }
}
