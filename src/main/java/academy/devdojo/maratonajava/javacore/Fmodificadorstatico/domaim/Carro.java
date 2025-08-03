package academy.devdojo.maratonajava.javacore.Fmodificadorstatico.domaim;

public class Carro {
    private String nome;
    private double velocidadeMaxima;
    private static double vetVelocidadeLimite = 250;

    public Carro(String nome, double velocidadeMaxima) {
        this.nome = nome;
        this.velocidadeMaxima = velocidadeMaxima;

    }

    public void imprime(){
        System.out.println("----------");
        System.out.println(this.nome);
        System.out.println(this.velocidadeMaxima);
        System.out.println(Carro.vetVelocidadeLimite);
    }

    public static void setVetVelocidadeLimite(double vetVelocidadeLimite){
        Carro.vetVelocidadeLimite = vetVelocidadeLimite;
    }

    public static double getVetVelocidadeLimite(){
        return Carro.vetVelocidadeLimite;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVelocidadeMaxima() {
        return velocidadeMaxima;
    }

    public void setVelocidadeMaxima(double velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }


}
