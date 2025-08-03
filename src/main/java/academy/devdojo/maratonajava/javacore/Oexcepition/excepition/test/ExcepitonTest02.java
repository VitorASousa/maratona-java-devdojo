package academy.devdojo.maratonajava.javacore.Oexcepition.excepition.test;

import java.io.File;
import java.io.IOException;

public class ExcepitonTest02 {
    public static void main(String[] args) throws IOException {
        criarNovoArquivo();
    }

    private static void criarNovoArquivo() throws IOException {
        File file = new File("arquivo\\test.txt");
        try {
            boolean isCreated = file.createNewFile();
            System.out.println("Arquivo Criado " + isCreated);
        } catch (IOException e) {
            //nunca de ixar o catch em branco e ñ colocar regra de negócio dentro
            e.printStackTrace();
            throw e;
        }

    }
}
