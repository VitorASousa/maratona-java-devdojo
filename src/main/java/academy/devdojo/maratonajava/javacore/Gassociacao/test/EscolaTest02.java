package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Aluno;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Local;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Professor;
import academy.devdojo.maratonajava.javacore.Gassociacao.domaim.Seminario;

public class EscolaTest02 {
    public static void main(String[] args) {
        Local local = new Local("Rua dos desaviasados");
        Seminario seminarioMatematica = new Seminario("Geometria", local);
        Seminario[] seminarios = {seminarioMatematica};

        Professor professor1 = new Professor("Rogerio", "Matemática", seminarios);
        Professor professor2 = new Professor("Augusto", "Banco de dados", seminarios);
        Professor professor3 = new Professor("Alef", "Front-end", seminarios);

        Aluno aluno1 = new Aluno("Vitor", 20);
        Aluno aluno2 = new Aluno("Maria", 22);
        Aluno aluno3 = new Aluno("José", 19);

        Aluno[] alunos = {aluno1, aluno2, aluno3};
        seminarioMatematica.setAlunos(alunos);
        Professor[] professors = {professor1, professor2, professor3};
        seminarioMatematica.setProfessors(professors);

        seminarioMatematica.imprimi();
        professor1.imprimi();

    }
}
