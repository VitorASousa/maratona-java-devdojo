package academy.devdojo.maratonajava.javacore.Gassociacao.domaim;

public class Professor {
    private String nome;
    private  String especialidade;
    private Seminario[] seminarios;

    public Professor(String nome, String especialidade, Seminario[] seminarios) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.seminarios = seminarios;
    }

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Professor(String nome) {
        this.nome = nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Seminario[] getSeminarios() {
        return seminarios;
    }

    public void setSeminarios(Seminario[] seminarios) {
        this.seminarios = seminarios;
    }

    public void imprimi(){
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("*** Professor ***");
        System.out.println("Nome: "+this.nome);
        System.out.println("Especialidade: "+this.especialidade);
        if (seminarios ==null){
            System.out.println("Seminário: Esse professor não está associado a nenhum ceminário");
            return;
        }
        System.out.print("Seminários: ");
        for (Seminario seminario: seminarios){
            System.out.print(seminario.getTitulo()+" |");
        }
    }

    public void print(){
        System.out.println("-----------");
        System.out.println("Professor" + this.nome);
        if(this.seminarios == null) return;
        System.out.println("Seminarios cadastrados");
        for (Seminario seminario : this.seminarios) {
            System.out.println(seminario.getTitulo());
            System.out.println(seminario.getLocal().getNome());
            if (seminario.getAlunos() == null) continue;
            System.out.println("*** Alunos ***");
            for (Aluno aluno : seminario.getAlunos()) {
                System.out.println("Nome: "+aluno.getNome() +  "Idade: " + aluno.getIdade());
            }
        }
    }
}
