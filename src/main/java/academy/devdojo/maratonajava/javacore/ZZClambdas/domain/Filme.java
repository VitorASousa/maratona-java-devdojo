package academy.devdojo.maratonajava.javacore.ZZClambdas.domain;

public class Filme {
    private String title;
    private int quantity;

    @Override
    public String toString() {
        return "Filme{" +
                "title='" + title + '\'' +
                ", quantity=" + quantity +
                '}';
    }

    public Filme(String name, int quantity) {
        this.title = name;
        this.quantity = quantity;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }
}
