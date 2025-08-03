package academy.devdojo.maratonajava.javacore.Fmodificadorstatico.domaim;

public class Filme {
    private String nome;
    private static int[] epsodios;
    // 0 - Bloco de inicializção estático é executado quando a JVM carregar a classe
    // 1 - Alocado espço em memória pro objeto
    // 2 - Cada atributo de classe é criado e inicializado com valores defaoult ou o que for passado
    // 3 - Bloco de inicialização é executado
    // 4 - Construtor é executado

    static {
        System.out.println("Dentro do bloco de inicicalização");
        Filme.epsodios = new int[100];
        for (int i = 0; i < Filme.epsodios.length; i++) {
            Filme.epsodios[i] = i+1;
        }
    }

    public Filme(String nome){
        this.nome = nome;
    }

    public Filme() {

        for (int epsodio: Filme.epsodios){
            System.out.print(epsodio + " ");

        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

//    public int[] getEpsodios() {
//        return Filme.epsodios;
//    }
}
