package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepeticao04 {
    public static void main(String[] args) {
        // Dado um valor de um carro, descubra quantas vezes el pode ser parcelado
        // Condição valor da parcela >= 1000

        double valorCarro = 50000;
        for (int parcela = 0; parcela <= valorCarro; parcela++) {
            double valorParcela = valorCarro / parcela;
            System.out.println("Parcela " + parcela + " R$ " + valorParcela);
            if (valorParcela <= 1000) {
                break;
            }
        }

    }
}
