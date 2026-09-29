package Instruções;

public class InstrucoesControle {
    public static void main(String[] args) {
        System.out.println("BREAK");
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break; // Encerra o loop quando i e igual a 5
            }
            System.out.println("Iteração: " + i);
        }

        System.out.println("\nCONTINUE");
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                continue; //pula a iteração para numeros pares
            }
            System.out.println("interação impar: " + i);
        }

    }
}




