package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio;

public class Empresa {
    private String nome;
    private Gerente[] gerentes;

    public Empresa(String nome) {
        this.nome = nome;
    }

    public Empresa(String nome, Gerente[] gerentes) {
        this.nome = nome;
        this.gerentes = gerentes;
    }

    public void imprime(){
        System.out.println(this.nome);
        if(gerentes == null) return;

        for (Gerente gerente : gerentes) {
            System.out.println(gerente.getNome());
        }


    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Gerente[] getGerentes() {
        return gerentes;
    }

    public void setGerentes(Gerente[] gerentes) {
        this.gerentes = gerentes;
    }
}
