package academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim;

public class Televisao extends Produto{

    public Televisao(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calcular imposto da Televião");
        return this.valor * 0.21;
    }
}
