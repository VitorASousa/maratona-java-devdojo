package academy.devdojo.maratonajava.javacore.Npolimosfismo.domaim;

public class Tomate extends Produto{
    private String dataDeValidade;
    public static final double IMPOSTO_POR_CETO = 0.06;

    public Tomate(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o imposto do tomate");
        return this.valor * IMPOSTO_POR_CETO;
    }

    public String getDataDeValidade() {
        return dataDeValidade;
    }

    public void setDataDeValidade(String dataDeValidade) {
        this.dataDeValidade = dataDeValidade;
    }
}
