package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.Pessoa;

public class PessoaTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Vitor");
        pessoa.setIdade(8);
        System.out.println(pessoa.getNome());
        System.out.println(pessoa.getIdade());
    }
}
