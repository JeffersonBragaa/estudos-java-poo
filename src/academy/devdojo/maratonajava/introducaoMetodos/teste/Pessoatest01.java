package academy.devdojo.maratonajava.introducaoMetodos.teste;

import academy.devdojo.maratonajava.introducaoMetodos.dominio.Pessoa;

public class Pessoatest01 {
    static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
//        pessoa.nome = "Jefferson";
//        pessoa.idade = 24;

        pessoa.setNome("Jefferson");
        pessoa.setIdade(70);

        System.out.println(pessoa.getNome());
        System.out.println(pessoa.getIdade());

        // prox aula 55 
    }
}
