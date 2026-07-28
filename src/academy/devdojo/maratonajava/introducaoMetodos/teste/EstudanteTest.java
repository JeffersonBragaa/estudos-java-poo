package academy.devdojo.maratonajava.introducaoMetodos.teste;

import academy.devdojo.maratonajava.introducaoMetodos.dominio.Estudante;
import academy.devdojo.maratonajava.introducaoMetodos.dominio.ImpressoraEstudante;

public class EstudanteTest {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante imprime = new ImpressoraEstudante();

        estudante01.nome = "Jefferson";
        estudante01.idade = 24;
        estudante01.sexo = 'M';


        estudante02.nome = "Maria";
        estudante02.idade = 24;
        estudante02.sexo = 'F';

        imprime.imprimir(estudante01);
        imprime.imprimir(estudante02);


    }
}