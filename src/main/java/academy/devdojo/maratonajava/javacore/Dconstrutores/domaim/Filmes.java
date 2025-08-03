package academy.devdojo.maratonajava.javacore.Dconstrutores.domaim;

public class Filmes {
    private String nome;
    private String genero;
    private int temporadas;
    private double avaliacao;

    public Filmes(String nome, String genero, int temporadas) {
        this.nome = nome;
        this.genero = genero;
        this.temporadas = temporadas;
    }

    public Filmes(String nome, String genero, int temporadas, double avaliacao) {
        this(nome, genero, temporadas);
        this.avaliacao = avaliacao;
    }


    public void imprime() {
        System.out.println("Nome " + this.nome);
        System.out.println("Genero " + this.genero);
        System.out.println("Temporads " + this.temporadas);
        System.out.println("Avaliação " + this.avaliacao);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getTemporadas() {
        return this.temporadas;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }
}
