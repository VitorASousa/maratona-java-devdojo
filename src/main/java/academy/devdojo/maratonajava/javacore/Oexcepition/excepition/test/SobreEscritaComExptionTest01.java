package academy.devdojo.maratonajava.javacore.Oexcepition.excepition.test;

import academy.devdojo.maratonajava.javacore.Oexcepition.excepition.domaim.Funcionario;
import academy.devdojo.maratonajava.javacore.Oexcepition.excepition.domaim.LoginInvalidoExcepton;
import academy.devdojo.maratonajava.javacore.Oexcepition.excepition.domaim.Pessoa;

import java.io.FileNotFoundException;

public class SobreEscritaComExptionTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        Funcionario funcionario = new Funcionario();

        try {
            funcionario.salvar();
            pessoa.salvar();
        } catch (LoginInvalidoExcepton | FileNotFoundException e) {
           e.printStackTrace();
        }
    }
}
