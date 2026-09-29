package Io;
import java.util.Scanner;

public class Scannerexemple {
    public static void main(String[] args) {
    //iniciar
    Scanner scanner = new Scanner(System.in);

    System.out.print("Digite seu nome: ");
    String nome = scanner.next();
    System.out.print("Digite sua idade: ");
    int idade = scanner.nextInt();

    //Ação de saida
    System.out.println(" ola, " + nome + ". Você tem " + idade + " anos.");

    //encerrar
    scanner.close ();
    }
}