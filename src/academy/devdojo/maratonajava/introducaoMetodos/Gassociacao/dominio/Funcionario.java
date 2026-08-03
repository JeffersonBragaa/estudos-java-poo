package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio;
import academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio.Nucleo;
public class Funcionario {
    private String nome;
    private Nucleo nucleo;

    public void imprime(){
        System.out.println(this.nome);
        if(nucleo != null){
            System.out.println(nucleo.getNucleo());
        }
    }

    public Funcionario(String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Nucleo getNucleo() {
        return nucleo;
    }

    public void setNucleo(Nucleo nucleo) {
        this.nucleo = nucleo;
    }
}
