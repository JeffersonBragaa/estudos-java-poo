package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Jogador;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Time;

public class JogadorTest03 {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("Cafu");
        Jogador jogador2 = new Jogador("Romário");
        Time time = new Time("Seleção Brasileira");
        Jogador[] jogadores = {jogador1, jogador2};

        jogador1.setTime(time);
        jogador2.setTime(time);
        time.setJogadores(jogadores);

        System.out.println("--- Jogadores ---");
        jogador1.imprime();
        jogador2.imprime();

        System.out.println("--- Time ---");
        time.imprime();
    }
}
