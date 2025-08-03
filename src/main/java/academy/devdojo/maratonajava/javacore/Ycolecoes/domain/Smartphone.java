package academy.devdojo.maratonajava.javacore.Ycolecoes.domain;

public class Smartphone {
    private String serialNumber;
    private String marca;

    public Smartphone(String serial, String marca) {
        this.serialNumber = serial;
        this.marca = marca;
    }


    // Reflexivo: x.equals(x) tem que ser true para tudo que for diferente de null.
    // Consistente: x.equals(x) sempre retorna true se x for diferente de null.
    // Simétrico: para x e y diferentes de null, se x.equals(y) == true, y.equals(x) == true.
    // Transitividade: para x, y, e z diferentes de null, se x.equals(y) == true, e x.equals(z) == true, y.equals(z) == true, e z.equals(y) == true.
    // para x diferente de null, x.equals(null) tem que retornar false.
    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (this.getClass() != obj.getClass()) return false;
        Smartphone smartphone = (Smartphone) obj;
        return serialNumber != null && serialNumber.equals(smartphone.serialNumber);

    }

    // se x.equals(y) == true, y.hashCode(x) == x.hashCode().
    // y.hashCode() == x.hashCode() não necessariamente o equals de y.equals(x) tem que ser true.
    // x.equals(y) == false
    // y.hashCode() != x.hashCode() x.equals(y) deverá ser false.
    @Override
    public int hashCode() {
        return serialNumber == null ? 0 : this.serialNumber.hashCode();
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "serialNumber='" + serialNumber + '\'' +
                ", marca='" + marca + '\'' +
                '}';
    }

    public String getSerialNumberl() {
        return serialNumber;
    }

    public void setSerialNumberl(String serial) {
        this.serialNumber = serial;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
