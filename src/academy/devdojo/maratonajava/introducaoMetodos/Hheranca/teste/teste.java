package academy.devdojo.maratonajava.introducaoMetodos.Hheranca.teste;

import academy.devdojo.maratonajava.introducaoMetodos.Hheranca.dominio.Endereco;
import academy.devdojo.maratonajava.introducaoMetodos.Hheranca.dominio.Funcionario;
import academy.devdojo.maratonajava.introducaoMetodos.Hheranca.dominio.Pessoa;

public class teste {
    static void main(String[] args) {
        Endereco endereco = new Endereco();
        endereco.setRua("Rua 3");
        endereco.setCep("3895-745");

        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Jefferson");
        pessoa.setCpf("111.111.111-11");
        pessoa.setEndereco(endereco);

        pessoa.imprime();
        System.out.println("----------------------------");
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Fernando");
        funcionario.setCpf("222.222.222-22");
        funcionario.setEndereco(endereco);
        funcionario.setSalario(12000.90);
        funcionario.imprime();
    }
}
