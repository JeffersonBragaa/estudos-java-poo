package academy.devdojo.maratonajava.introducaoMetodos.teste;

import academy.devdojo.maratonajava.introducaoMetodos.dominio.Funcionarios;

public class FuncionariosTest {
    static void main(String[] args) {
        Funcionarios funcionario01 = new Funcionarios();
        Funcionarios funcionario02 = new Funcionarios();

        funcionario01.setNome("Jefferson");
        funcionario01.setIdade(24);
        funcionario01.setSalario(new double[] {1200.00, 987.32, 2000.00});
        funcionario01.imprimir();
        System.out.println("Media: " + funcionario01.getMedia() );
    }
}
