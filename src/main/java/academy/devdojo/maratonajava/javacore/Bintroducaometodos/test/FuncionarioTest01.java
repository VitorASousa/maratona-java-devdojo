package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.Funcinario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcinario funcinario1 = new Funcinario();

        funcinario1.setNome("Vitor");
        funcinario1.setIdade(23);
        funcinario1.setSalario(new double[]{ 1200, 987, 2000});

        funcinario1.imprimeFuncionario();

    }
}
