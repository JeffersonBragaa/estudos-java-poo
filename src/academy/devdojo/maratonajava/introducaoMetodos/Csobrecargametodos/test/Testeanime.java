package academy.devdojo.maratonajava.introducaoMetodos.Csobrecargametodos.test;


import academy.devdojo.maratonajava.introducaoMetodos.Csobrecargametodos.dominio.Anime;

public class Testeanime {
    public static void main(String[] args) {
        Anime anime = new Anime();
        anime.init("naruto", "TV", 12, "aldeia da folha");
        anime.imprime();
        // prox aula 58
    }
}
