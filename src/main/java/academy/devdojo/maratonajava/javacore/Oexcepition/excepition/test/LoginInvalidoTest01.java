package academy.devdojo.maratonajava.javacore.Oexcepition.excepition.test;

import academy.devdojo.maratonajava.javacore.Oexcepition.excepition.domaim.LoginInvalidoExcepton;

import java.util.Scanner;

public class LoginInvalidoTest01 {
    public static void main(String[] args) {
        try {
            logar();
        }catch (LoginInvalidoExcepton e){
            e.printStackTrace();
        }
    }

    private static void logar() throws LoginInvalidoExcepton{
        Scanner scan = new Scanner(System.in);
        String usernameDB = "vitor";
        String senha = "123";
        System.out.println("Usuário");
        String usernameDigitado = scan.nextLine();
        System.out.println("Senha");
        String senhaDigitada = scan.nextLine();

        if(!usernameDB.equals(usernameDigitado) || !senha.equals(senhaDigitada)){
            throw new LoginInvalidoExcepton("Usuário ou Senha inválido");
        }

        System.out.println("Usuário logado com sucesso!");
    }
}
