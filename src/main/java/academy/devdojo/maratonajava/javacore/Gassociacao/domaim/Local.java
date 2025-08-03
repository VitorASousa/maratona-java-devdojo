package academy.devdojo.maratonajava.javacore.Gassociacao.domaim;

public class Local {
    private String nome;

    public Local(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void imprimi(){
        System.out.println("*** Local ***");
        System.out.println(this.nome);
    }
}
