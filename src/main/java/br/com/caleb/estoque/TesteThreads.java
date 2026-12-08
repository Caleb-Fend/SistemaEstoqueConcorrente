
package br.com.caleb.estoque;

public class TesteThreads {

    public static void main(String[] args) {

        Thread usuario1 = new Thread(
                new TarefaEstoque("Usuário 1")
        );

        Thread usuario2 = new Thread(
                new TarefaEstoque("Usuário 2")
        );

        Thread usuario3 = new Thread(
                new TarefaEstoque("Usuário 3")
        );

        usuario1.start();
        usuario2.start();
        usuario3.start();

        try {

            usuario1.join();
            usuario2.join();
            usuario3.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("A execução principal foi interrompida.");
            return;

        }

        System.out.println("Todas as operações foram concluídas.");
    }
}
