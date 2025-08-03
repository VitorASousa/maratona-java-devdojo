package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.nio.file.Path;
import java.nio.file.Paths;

public class RelativizeTest01 {
    public static void main(String[] args) {
        Path dir = Paths.get("/home/vitor");
        Path clazz = Paths.get("/home/vitor/devdojo/OlaMundo.java");
        Path pathToClass = dir.relativize(clazz);
        System.out.println(pathToClass);

        Path absoluto1 = Paths.get("/home/vitor");
        Path absoluto2 = Paths.get("/user/local");
        Path absoluto3 = Paths.get("/home/vitor/devdojo/OlaMundo.java");
        Path relativo1 = Paths.get("temp");
        Path relativo2 = Paths.get("temp/temp.21212");

        System.out.println("1 "+ absoluto1.relativize(absoluto3));
        System.out.println("2 "+ absoluto3.relativize(absoluto1));
        System.out.println("3 "+ absoluto1.relativize(absoluto2));
        System.out.println("3 "+ relativo1.relativize(relativo2));
        System.out.println("3 "+ relativo2.relativize(relativo1));

    }
}
