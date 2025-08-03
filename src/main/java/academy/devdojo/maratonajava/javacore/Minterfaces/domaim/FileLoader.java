package academy.devdojo.maratonajava.javacore.Minterfaces.domaim;

public class FileLoader implements DataLoader, DataRemover {
    @Override
    public void load() {
        System.out.println("Carregando dados de outro arquivo");
    }

    @Override
    public void remove() {
        System.out.println("Deletando dados de um arquivo");
    }

    @Override
    public void checkPermition() {
        System.out.println("Checando permissões no arquivos");
    }
}
