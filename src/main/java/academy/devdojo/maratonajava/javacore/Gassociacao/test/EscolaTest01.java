package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Escola;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Professor;

public class EscolaTest01 {
    public static void main(String[] args) {
        Professor professor1 = new Professor("Jorge");
        Professor professor2 = new Professor("Matheus");
        Professor professor3 = new Professor("Rafael");

        Professor[] professores = {professor1, professor2, professor3};
        Escola escola = new Escola("Alberto Conte");

        escola.imprime();
    }
}
