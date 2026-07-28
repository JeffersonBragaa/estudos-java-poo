package academy.devdojo.maratonajava.introducaoMetodos.teste;

import academy.devdojo.maratonajava.introducaoMetodos.dominio.Calculadora;


public class CalculadoraTest {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.soma(1, 2);
        calculadora.subtracao();

        double result = calculadora.divisao(1, 2);
        System.out.println(result);
        calculadora.multiplicacao(10, 3);

    }
}
