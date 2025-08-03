package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.File;
import java.io.IOException;

public class FileTest02 {
    public static void main(String[] args) throws IOException {
        File fileDiretorio = new File("pasta");
        boolean isDiretorioCriado = fileDiretorio.mkdir();
        System.out.println(isDiretorioCriado);

//        File fileArquivoDiretorio = new File("C:\\JavaEstudos\\maratonaJava\\pasta\\arquivo.txt");
//        boolean isFileCreated = fileArquivoDiretorio.createNewFile();
//        System.out.println(isFileCreated);


        File fileArquivoDiretorio = new File(fileDiretorio, "arquivo2.txt");
        boolean isFileCreated = fileArquivoDiretorio.createNewFile();
        System.out.println(isFileCreated);

        File isRenamed = new File(fileDiretorio, "arquivo2_renomeado.txt");
        boolean isFileRenamed = fileArquivoDiretorio.renameTo(isRenamed);
        System.out.println(isFileRenamed);

        File dirRenamed = new File("pasta_renomeada");
        boolean isDirRenamed = fileDiretorio.renameTo(dirRenamed);
        System.out.println(isDirRenamed);
    }
}
