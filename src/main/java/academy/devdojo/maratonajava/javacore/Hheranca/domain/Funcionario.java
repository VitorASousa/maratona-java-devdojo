package academy.devdojo.maratonajava.javacore.Hheranca.domain;

public class Funcionario extends Pessoa {
    private double salario;

    static {
        System.out.println("Dentro do bloco statico de funcionario");
    }

    {
        System.out.println("dentro do bloco inicialização funcionario 1");
    }
    {
        System.out.println("dentro do bloco inicialização funcionario 2");
    }

    public Funcionario(String nome){
        super(nome);
        System.out.println("dentro do construtor de funcionario");
    }

    public void imprime(){
        super.imprime();
        System.out.println(this.salario);
    }

    public void relatorioPagamento(){
        System.out.println("Eu "+this.nome+" recebi o salário de R$"+this.salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
