package academy.devdojo.maratonajava.introducaoMetodos.teste;

import academy.devdojo.maratonajava.introducaoMetodos.dominio.Calculadora;

public class CalculadoraTest02 {
    public static void main(String[] args){
        Calculadora calculadora = new Calculadora();

        int[] numeros = {1, 2, 3, 4, 5};

        calculadora.somaArray(numeros);
        calculadora.somaVarArgs(2,2,3,4,5,6,98,7);
    }
}
