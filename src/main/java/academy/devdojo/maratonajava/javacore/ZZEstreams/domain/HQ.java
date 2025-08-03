package academy.devdojo.maratonajava.javacore.ZZEstreams.domain;

import java.util.Objects;

public class HQ {
    private String title;
    private double price;
    private Category category;

    public HQ(String title, double price, Category category) {
        this.title = title;
        this.price = price;
        this.category = category;
    }

    public HQ(String title, double price) {
        this.title = title;
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HQ)) return false;
        HQ hq = (HQ) o;
        return Objects.equals(title, hq.title);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(title);
    }

    @Override
    public String toString() {
        return "Quadrinhos{" +
                "title='" + title + '\'' +
                ", price=" + price +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }
}
