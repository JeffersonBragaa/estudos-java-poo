package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Funcionario;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Nucleo;

public class funcionariotest02 {
    static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("Juninho");
        Nucleo nucleo = new Nucleo("pesquisa geografica");

        funcionario1.setNucleo(nucleo);
        funcionario1.imprime();


    }
}
