package academy.devdojo.maratonajava.introducaoMetodos.Dconstrutor.test;


import academy.devdojo.maratonajava.introducaoMetodos.Dconstrutor.domain.Anime;

public class Testeanime {
    public static void main(String[] args) {
        Anime anime = new Anime("DBZ","TV", 12, "aldeia da folha", "NNV Filmes");
        anime.imprime();
        // prox aula 58
    }
}
