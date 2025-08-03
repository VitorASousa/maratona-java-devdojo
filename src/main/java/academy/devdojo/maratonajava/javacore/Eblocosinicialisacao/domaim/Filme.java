package academy.devdojo.maratonajava.javacore.Eblocosinicialisacao.domaim;

public class Filme {
    private String nome;
    private int[] epsodios;

    // 1 - Alocado espço em memória pro objeto
    // 2 - Cada atributo de classe é criado e inicializado com valores defaoult ou o que for passado
    // 3 - Bloco de inicialização é executado
    // 4 - Construtor é executado

    {
        epsodios = new int[100];
        for (int i = 0; i < epsodios.length; i++) {
            epsodios[i] = i+1;
        }
    }

    public Filme(String nome){
        this.nome = nome;
    }

    public Filme() {

        for (int epsodio: this.epsodios){
            System.out.print(epsodio + " ");

        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

    public int[] getEpsodios() {
        return epsodios;
    }
}
