package academy.devdojo.maratonajava.javacore.ZZDoptional.domain;

public class Filme {
    private Integer id;
    private String title;
    private int minutes;

    public Filme(Integer id, String title, int minutes) {
        this.id = id;
        this.title = title;
        this.minutes = minutes;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", minutes=" + minutes +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getMinutes() {
        return minutes;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
}
