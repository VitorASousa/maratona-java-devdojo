package academy.devdojo.maratonajava.javacore.Gassociacao.domaim;

public class Seminario {
    private String titulo;
    private Local local;
    private Aluno[] alunos;
    private Professor[] professors;

    public Seminario(String titulo, Local local, Aluno[] alunos, Professor[] professors) {
        this.titulo = titulo;
        this.local = local;
        this.alunos = alunos;
        this.professors = professors;
    }

    public Seminario(String titulo, Local local, Aluno[] alunos) {
        this.titulo = titulo;
        this.local = local;
        this.alunos = alunos;
    }

    public Seminario(String titulo, Local local) {
        this.titulo = titulo;
        this.local = local;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public void setAlunos(Aluno[] alunos) {
        this.alunos = alunos;
    }

    public Professor[] getProfessors() {
        return professors;
    }

    public void setProfessors(Professor[] professors) {
        this.professors = professors;
    }

    public void imprimi() {
        System.out.println("*** Seminario ***");
        System.out.println("Título: " + this.titulo);
        System.out.println("Local: " + local.getNome());
        verificarAlunos();
        verificarProfessor();
    }

    private void verificarAlunos() {
        if (alunos == null) {
            System.out.println("Alunos: Esse seminário não possui Alunos");
        } else if (alunos.length == 1) {
            System.out.print("Aluno: ");
            for (Aluno aluno : alunos) {
                System.out.print(aluno.getNome()+" "+ aluno.getIdade()+" Anos ");
            }
            System.out.println();
        } else {
            System.out.print("Alunos: ");
            for (Aluno aluno : alunos) {
                System.out.print(aluno.getNome()+" "+ aluno.getIdade()+" Anos | ");
            }
            System.out.println();
        }
    }

    private void verificarProfessor() {
        if (professors == null) {
            System.out.println("Professores: Esse seminário não possui Professores");
        } else if (professors.length == 1) {
            System.out.print("Professor: ");
            for (Professor professor : professors) {
                System.out.print(professor.getNome()+" "+ professor.getEspecialidade());
            }
        } else {
            System.out.print("Professores: ");
            for (Professor professor : professors) {
                System.out.print(professor.getNome()+" "+ professor.getEspecialidade()+" | ");
            }
        }
    }
}
