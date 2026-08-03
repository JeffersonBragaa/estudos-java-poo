package academy.devdojo.maratonajava.introducaoMetodos.Fmodificadorestatico.domain;

public class Carro {
    private String nome;
    private double velocidadeMax;
    public static double velocidadeLmt = 250;

    public Carro(String nome, double velocidadeMax) {
        this.nome = nome;
        this.velocidadeMax = velocidadeMax;
    }

    public void imprime(){
        System.out.println("----------------------");
        System.out.println("Nome: "+ this.nome);
        System.out.println("Velocidade maxima: "+ this.velocidadeMax);
        System.out.println("Velocidade limitada: "+ Carro.velocidadeLmt);
        System.out.println("----------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVelocidadeMax() {
        return velocidadeMax;
    }

    public void setVelocidadeMax(double velocidadeMax) {
        this.velocidadeMax = velocidadeMax;
    }

}
