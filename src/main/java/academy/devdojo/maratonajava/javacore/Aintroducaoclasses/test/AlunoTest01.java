package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.domaim.Aluno;

public class AlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Vitor";
        aluno.idade = 20;
        aluno.sexo = 'M';

        System.out.println(aluno.nome +"\n"+ aluno.idade + "\n"+ aluno.sexo);

    }
}
