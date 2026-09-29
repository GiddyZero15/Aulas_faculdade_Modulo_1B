package funcoes;

public class PassagemDeParametros {

    // Método que tenta modificar um valor primitivo (passagem por valor)
    public static void modificarValor(int numero) {
        numero = numero * 2; // Esta alteração não afetará a variável original
        System.out.println("Dentro do método (valor primitivo): " + numero);
    }

    // Método que modifica um objeto
    public static void modificarObjeto(Pessoa pessoa) {
        pessoa.nome = "João"; // Modifica o estado do objeto
    }

    // Método que tenta reatribuir uma referência
    public static void reatribuirObjeto(Pessoa pessoa) {
        pessoa = new Pessoa(); // Cria uma nova referência local
        pessoa.nome = "Maria"; // Não afeta o objeto original
    }

    public static void main(String[] args) {

        // Passagem por valor (primitivos)
        int numero = 10;

        System.out.println("Antes do método (valor primitivo): " + numero);
        modificarValor(numero);
        System.out.println("Depois do método (valor primitivo): " + numero);

        System.out.println("\n-------------");

        // Passagem de referência (objetos)
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Carlos";

        System.out.println("Antes do método (objeto): " + pessoa.nome);

        modificarObjeto(pessoa);
        System.out.println("Após modificar objeto: " + pessoa.nome);

        reatribuirObjeto(pessoa);
        System.out.println("Após tentar reatribuir: " + pessoa.nome);
    }

    // Classe simples para exemplo
    static class Pessoa {
        String nome;
    }
}