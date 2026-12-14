package academy.devdojo.maratonajava.introducaoMetodos.Gassociacao.test;

import java.util.Scanner;

public class LeituraTeclado {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite seu nome completo abaixo:");
        String nome = entrada.nextLine();
        System.out.println("Digite sua idade: ");
        int idade = entrada.nextInt();
        System.out.println("Digite seu sexo M ou F: ");
        char c = entrada.next().charAt(0);
        System.out.println("---------------------------------");
        System.out.println("Nome "+ nome);
        System.out.println("Idade "+ idade);
        System.out.println("Sexo "+ c);
    }
}
