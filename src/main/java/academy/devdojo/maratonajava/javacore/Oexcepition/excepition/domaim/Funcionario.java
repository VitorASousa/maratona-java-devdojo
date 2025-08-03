package academy.devdojo.maratonajava.javacore.Oexcepition.excepition.domaim;

import java.io.FileNotFoundException;

public class Funcionario extends Pessoa {
    @Override
    public void salvar() throws LoginInvalidoExcepton{
        System.out.println("Salvando funcionário");
    }
}
