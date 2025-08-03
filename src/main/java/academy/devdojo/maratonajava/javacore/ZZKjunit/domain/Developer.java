package academy.devdojo.maratonajava.javacore.ZZKjunit.domain;

public class Developer extends Employee{

    private String mainLangue;

    public Developer(int id, String mainLangue) {
        super(id);
        this.mainLangue = mainLangue;
    }

    public String getMainLangue() {
        return mainLangue;
    }

}
