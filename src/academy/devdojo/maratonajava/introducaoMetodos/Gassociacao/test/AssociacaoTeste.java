package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Aluno;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Local;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Professor;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Seminario;

public class AssociacaoTeste {
    static void main() {
        Local local = new Local("Rua da Unifei");
        Aluno aluno = new Aluno("Jefferson", 25);
        Professor professor = new Professor("Olmes Oliveira", "Maratona e Programacao");
        Aluno[] alunosParaSeminario = {aluno};
        Seminario seminarios = new Seminario("Como virar uma maquina de codar ?", alunosParaSeminario, local);


        Seminario[] seminariosDisponiveis = {seminarios};

        professor.setSeminarios(seminariosDisponiveis);

        professor.imprime();
    }
}
