package academy.devdojo.maratonajava.introducaoMetodos.dominio;

public class Calculadora {
    public void soma(int a, int b) {
        System.out.println(a + 1 + 1 +b);
    }

    public void subtracao(){
        System.out.println(10-5);
    }

    public double divisao(double a, double b){
        return a/b;
    }

    public void multiplicacao(int a, int b){
        System.out.println(a * b);
    }

    public void  somaArray(int[] numeros){
        int soma = 0;

        for(int num : numeros){
            soma += num;
        }
        System.out.println(soma);
    }

    public  void somaVarArgs(int n,int... numeros){
        int soma = 0;

        for(int num : numeros){
            soma += num;
        }
        System.out.println(soma - n);
    }

}
