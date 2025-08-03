package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Aluno;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Local;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Professor;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Seminario;

public class EscolaTeste03 {

    public static void main(String[] args) {
        Local local = new Local("Rua das laranjeiras");
        Aluno aluno = new Aluno("Vitor", 21);
        Professor professor = new Professor("Augusto", "Banco de dados");
        Aluno[] alunosParaSeminario = {aluno};
        Seminario seminario = new Seminario("Relacinamento de BD", local, alunosParaSeminario);

        Seminario[] seminariosDisponiveis = {seminario};
        professor.setSeminarios(seminariosDisponiveis);

        professor.print();
    }
}
