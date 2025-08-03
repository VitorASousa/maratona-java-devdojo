package academy.devdojo.maratonajava.javacore.Hheranca.test;

import academy.devdojo.maratonajava.javacore.Hheranca.domain.Endereco;
import academy.devdojo.maratonajava.javacore.Hheranca.domain.Funcionario;
import academy.devdojo.maratonajava.javacore.Hheranca.domain.Pessoa;

public class HerancaTest01 {
    public static void main(String[] args) {
        Endereco endereco = new Endereco();
        endereco.setRua("Avenida Paulista");
        endereco.setCep("04430-000");

        Pessoa pessoa = new Pessoa("Vitor");

        pessoa.setCpf("485.009.528-30");
        pessoa.setEndereco(endereco);

        pessoa.imprime();
        System.out.println("------------");
        Funcionario funcionario = new Funcionario("Augusto");

        funcionario.setCpf("191.876.311-x");
        funcionario.setEndereco(endereco);
        funcionario.setSalario(1300);

        funcionario.imprime();

        funcionario.relatorioPagamento();

    }
}
