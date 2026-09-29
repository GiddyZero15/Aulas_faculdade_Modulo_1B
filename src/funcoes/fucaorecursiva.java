package funcoes;

public class fucaorecursiva {
    // Metodo recursivo para calcular o fatorial

// n! = n -(n-1)=(n-2)_ 3 2 1

    int fatorial(int n) {
// Case base: fatorial de 0 ou 1 é 1
        if (n == 0 || n == 1) {
            return 1;
        } else {
            //Chamada recursiva: n * fatorial de (n-1)
            System.out.println("recursivo contador = " + n);
            return n * fatorial(n - 1);

        }

    }

    public static void main(String[] args) {
        fucaorecursiva exemplo = new fucaorecursiva();
        int numero = 5;
        int resultado = exemplo.fatorial(numero);
        System.out.println("Fatorial de " + numero + " e " + resultado);
    }
}
