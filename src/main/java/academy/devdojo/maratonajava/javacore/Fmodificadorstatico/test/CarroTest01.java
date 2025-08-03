package academy.devdojo.maratonajava.javacore.Fmodificadorstatico.test;

import academy.devdojo.maratonajava.javacore.Fmodificadorstatico.domaim.Carro;

public class CarroTest01 {
    public static void main(String[] args) {

        Carro.setVetVelocidadeLimite(100);

        Carro c1 = new Carro("BMW", 280);
        Carro c2 = new Carro("Mercedes", 275);
        Carro c3 = new Carro("Audi", 290);



        c1.imprime();
        c2.imprime();
        c3.imprime();
    }
}
