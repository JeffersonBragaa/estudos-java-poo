package academy.devdojo.maratonajava.introducaoMetodos.dominio;

public class Funcionarios {
    private String nome;
    private int idade;
    private double[] salario;
    private  double media;
    public void imprimir(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        if(salario == null) return;
        for(double salario : salario){
            System.out.println(salario);
        }

    }
    public void imprimirMediaSalarial(double... salarios){
        if(salarios == null) return;
        int cont = 0;
        double soma = 0;
        for(double salario : salarios){
            soma += salario;
            cont++;
        }

        System.out.println(soma / cont);
        System.out.println("\n-----------------------------\n");
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSalario(double[] salario) {
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double[] getSalario() {
        return salario;
    }

    public double getMedia() {

        double[] salarios = getSalario();

        int cont = 0;
        double soma = 0;
        for(double salario : salarios){
            soma += salario;
            cont++;
        }

        media = soma / cont;

        return media;
    }

}
