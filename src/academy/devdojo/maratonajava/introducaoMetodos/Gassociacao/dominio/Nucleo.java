package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.dominio;

public class Nucleo {
    private String nucleo;
    private Funcionario[] funcionarios;

    public Nucleo(String nucleo) {
        this.nucleo = nucleo;
    }

    public Nucleo(String nucleo, Funcionario[] funcionarios) {
        this.nucleo = nucleo;
        this.funcionarios = funcionarios;
    }


    public void imprime(){
        System.out.println(this.nucleo);
        if(funcionarios == null) return;;
        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario.getNome());
        }

    }

    public Funcionario[] getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(Funcionario[] funcionarios) {
        this.funcionarios = funcionarios;
    }



    public String getNucleo() {
        return nucleo;
    }

    public void setNucleo(String nome) {
        this.nucleo = nucleo;
    }
}
