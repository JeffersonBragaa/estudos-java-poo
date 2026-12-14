package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio;

public class Jogador {
    private final String nome;
    private Time time;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public void imprime() {
        System.out.println(nome);
        if (time != null) {
            System.out.println(time.getNome());
        }
    }

    public String getNome() {
        return nome;
    }

    public void setTime(Time time) {
        this.time = time;
    }
}
