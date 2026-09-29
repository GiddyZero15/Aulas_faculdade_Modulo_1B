package funcoes;

import java.util.function.Consumer;

public class Lambda {
    public static void main(String[] args) {
        //exemplo de função lamba que implementa a interface funcional consumer
        Consumer <String> imprimirMensaggem = mensagem -> System.out.println(mensagem);

        //Usando a função lambda para imprimir uma mensagem
        imprimirMensaggem.accept("ola mundo! este é um exemplo de função lambda.");
    }
}
