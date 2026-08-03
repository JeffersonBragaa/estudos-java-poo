package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Funcionario;

public class funcionarioteste01 {
    static void main(String[] args) {
        Funcionario olmes = new Funcionario("Olmes");
        Funcionario phili = new Funcionario("phili");
        Funcionario elisa = new Funcionario("elisa");

        Funcionario[] funcionarios = { olmes, phili, elisa};

        for (Funcionario funcionario : funcionarios) {
            funcionario.imprime();
        }

    }
}
