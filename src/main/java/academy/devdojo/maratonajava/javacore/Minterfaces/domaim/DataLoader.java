package academy.devdojo.maratonajava.javacore.Minterfaces.domaim;

public interface DataLoader {
    public static final int MAX_DATA_SIZE = 10;

    public abstract void load();

    public default void checkPermition() {
        System.out.println("Fazendo checagem");
    }


    public static void retriverMaxDataSize() {
        System.out.println("Dentro do retriverMaxDataSize na interface");
    }
}
