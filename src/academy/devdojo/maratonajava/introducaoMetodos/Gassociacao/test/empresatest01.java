package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Empresa;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Gerente;

public class empresatest01 {
    static void main(String[] args) {
        Gerente gerente = new Gerente("Jyraia");
        Gerente[] gerentes = {gerente};
        Empresa empresa = new Empresa("Mahle", gerentes);

        empresa.imprime();

    }
}
