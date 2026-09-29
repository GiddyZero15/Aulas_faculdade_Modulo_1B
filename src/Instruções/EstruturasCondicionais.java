package Instruções;

public class EstruturasCondicionais {

    public static void main(String[] args) {
        int numero = 10 ;

        //1. estrutura if
        if (numero > 0) {
            System.out.println("O número é positivo.");
        }

        //2. Estrutura if-else
        if (numero == 0) {
            System.out.println("O numero e par.");
        } else {
            System.out.println("o numero é impar.");
        }
        //Estrutura do if-else if-else ANINHADO
        if (numero > 0){
            System.out.println("O Número é positivo.");
        } else if (numero < 0) {
            System.out.println("o nunero é negativo.");
        } else if (numero == 0) {
            System.out.println("O número é Zero.");

            } else {
                System.out.println("Outro");
            }
        }
    }
