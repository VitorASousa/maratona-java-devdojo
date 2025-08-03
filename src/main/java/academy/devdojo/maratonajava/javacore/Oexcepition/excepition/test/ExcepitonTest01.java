package academy.devdojo.maratonajava.javacore.Oexcepition.excepition.test;

import java.io.File;
import java.io.IOException;

public class ExcepitonTest01 {
    public static void main(String[] args) {
        criarNovoArquivo();
    }

    private static void criarNovoArquivo() {
        File file = new File("arquivo\\test.txt");
        try {
            boolean isCreated = file.createNewFile();
            System.out.println("Arquivo Criado "+isCreated);
        } catch (IOException e){
            //nunca de ixar o catch em branco e ñ colocar regra de negócio dentro
            e.printStackTrace();
        }

    }
}
