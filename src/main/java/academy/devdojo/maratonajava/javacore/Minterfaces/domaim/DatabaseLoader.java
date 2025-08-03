package academy.devdojo.maratonajava.javacore.Minterfaces.domaim;

public class DatabaseLoader implements DataLoader, DataRemover {
    // private -> default -> protected -> public

    @Override
    public void load() {
        System.out.println("Carregando dados do banco de dados");
    }

    @Override
    public void remove() {
        System.out.println("Removendo do banco de dados");
    }

    @Override
    public void checkPermition() {
        System.out.println("Checando permissões no banco de dados");
    }

}
