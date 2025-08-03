package academy.devdojo.maratonajava.javacore.Lcalssesabstratas.tet;

import academy.devdojo.maratonajava.javacore.Lcalssesabstratas.domaim.Desenvolvedor;
import academy.devdojo.maratonajava.javacore.Lcalssesabstratas.domaim.Funcionario;
import academy.devdojo.maratonajava.javacore.Lcalssesabstratas.domaim.Gerente;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Gerente gerente1  = new Gerente("Marcio", 4000);
        Desenvolvedor desenvolvedor1  = new Desenvolvedor("Vitor", 7000);

        System.out.println(gerente1);
        System.out.println(desenvolvedor1);
        desenvolvedor1.imprime();
        gerente1.imprime();

    }
}
