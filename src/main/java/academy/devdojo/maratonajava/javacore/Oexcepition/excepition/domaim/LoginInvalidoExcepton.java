package academy.devdojo.maratonajava.javacore.Oexcepition.excepition.domaim;

public class LoginInvalidoExcepton extends Exception{
    public LoginInvalidoExcepton() {
        super("Login Inválido");
    }

    public LoginInvalidoExcepton(String message) {
        super(message);
    }
}
