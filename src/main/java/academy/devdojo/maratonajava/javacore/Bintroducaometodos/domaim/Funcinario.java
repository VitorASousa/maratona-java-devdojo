package academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim;

public class Funcinario {
    private String nome;
    private int idade;
    private double[] salario;
    private double media;

    public void imprimeFuncionario(){
        System.out.println("Nome do funcionario: " + this.nome);
        System.out.println("Idade: " + this.idade);
//        if (salario == null){
//            System.out.println("Não há salario");
//            return;
//        }
//        for (int i = 0; i < this.salario.length; i++) {
//            int j = 1;
//            j += i;
//            System.out.println("Salario " + j + " R$" + this.salario[i]);
//        }

        int j = 0;
        for (double i: salario){
            j++;
            System.out.print("| Salario " + j + " R$" + i);
        }

        mediaSaliral();

    }

//    public void mediaSaliral(){
//        double soma = 0;
//
//        for (int i = 0; i < this.salario.length; i++) {
//            soma += this.salario[i];
//        }
//
//        System.out.println("Média Salrial: R$" + (soma/this.salario.length));
//    }

    public void mediaSaliral(){
        if (salario == null) {
            return;
        }
        
        for (double i: salario) {
            media += i;
        }
        media /= this.salario.length;
        System.out.println("\nMédia Salrial: R$" + media);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double[] getSalario() {
        return salario;
    }

    public void setSalario(double[] salario) {
        this.salario = salario;
    }

    public double getMedia() {
        return media;
    }


}


