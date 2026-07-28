package academy.devdojo.maratonajava.introducaoMetodos.Eblocoinicialisacao.teste;

import academy.devdojo.maratonajava.introducaoMetodos.Eblocoinicialisacao.domain.Anime;

public class testanime01 {
    public static void main(String[] args) {
        Anime anime = new Anime();

        for (int episodio : anime.getEpisodios()) {

            System.out.print(episodio + " ");
        }

    }
}
