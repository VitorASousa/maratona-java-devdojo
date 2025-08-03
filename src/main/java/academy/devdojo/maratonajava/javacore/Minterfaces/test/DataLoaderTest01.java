package academy.devdojo.maratonajava.javacore.Minterfaces.test;

import academy.devdojo.maratonajava.javacore.Minterfaces.domaim.DataLoader;
import academy.devdojo.maratonajava.javacore.Minterfaces.domaim.DatabaseLoader;
import academy.devdojo.maratonajava.javacore.Minterfaces.domaim.FileLoader;

public class DataLoaderTest01 {
    public static void main(String[] args) {
        DatabaseLoader databaseLoader = new DatabaseLoader();
        FileLoader fileLoader = new FileLoader();
        databaseLoader.load();
        databaseLoader.remove();
        databaseLoader.checkPermition();
        fileLoader.load();
        fileLoader.remove();
        fileLoader.checkPermition();

    }
}
