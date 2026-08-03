package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Empresa;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Funcionario;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Nucleo;

public class funcionariotest03 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Maria Eduarda");
        Nucleo nucleo = new Nucleo("Doutorado");

        Funcionario funcionario2 = new Funcionario("Jefferson");

        Funcionario[] funcionarios = {funcionario, funcionario2};

        funcionario.setNucleo(nucleo);
        nucleo.setFuncionarios(funcionarios);

        System.out.println("------------------- Funcionario ------------------- ");
        funcionario.imprime();
        System.out.println("------------------- ------------------- ");

        System.out.println("------------------- Funcionario ------------------- ");
        nucleo.imprime();
        System.out.println("-------------------------------------- ");


    }
}
