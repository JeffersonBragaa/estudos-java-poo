package academy.devdojo.maratonajava.introducaoMetodos.Fmodificadorestatico.teste;

import academy.devdojo.maratonajava.introducaoMetodos.Fmodificadorestatico.domain.Carro;

public class carroteste01 {
    static void main(String[] args) {

        Carro.setVelocidadeLimite(50);

        Carro carro1 = new Carro("BMW", 280);
        Carro carro2 = new Carro("MER", 290);
        Carro carro3 = new Carro("hilux", 180);

        carro1.imprime();
        carro2.imprime();
        carro3.imprime();

        // prox aula 62
    }
}
