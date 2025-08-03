package academy.devdojo.maratonajava.javacore.Ycolecoes.domain;

import java.util.Objects;

public class Filme implements Comparable<Filme> {
    private Long id;
    private String nome;
    private double preco;
    private int quantidade;

    public Filme(Long id, String nome, double preco) {
        Objects.requireNonNull(id, "ID não pode ser nulo");
        Objects.requireNonNull(nome, "Nome não pode ser nulo");
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Filme(Long id, String nome, double preco, int qunatidade) {
        this(id, nome, preco);
        this.quantidade = qunatidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", qunatidade=" + quantidade +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Filme)) return false;
        Filme filme = (Filme) o;
        return Objects.equals(id, filme.id) && Objects.equals(nome, filme.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome);
    }

    @Override
    public int compareTo(Filme obj) {
        // negativo se o this < obj
        // se this == obj, return 0
        // positivo se this > obj

        // inicio
//        if (this.id < obj.getId()){
//            return -1;
//        }
//
//        if (this.id.equals(obj.getId())){
//            return 0;
//        }
//
//        return 1;
        // fim

          return this.nome.compareTo(obj.getNome());
//        return Double.compareTo(preco, obj.getNome());
//        return Double.valueOf(preco).compareTo(obj.getPreco());
//        return this.id.compareTo(obj.getId());
    }
}
