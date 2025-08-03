package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.Aluno;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim.ImpressoraAlunos;

public class AlunoTest02 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        aluno1.nome = "Vitor";
        aluno1.idade = 20;
        aluno1.sexo = 'M';

        aluno2.nome = "Maria";
        aluno2.idade = 21;
        aluno2.sexo = 'F';

        aluno1.imprime();
        aluno2.imprime();
    }
}
