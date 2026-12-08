package br.com.caleb.estoque;

public class TesteConcorrencia {

    public static void main(String[] args) {

        Thread usuario1 = new Thread(
                new TarefaVenda(1, 10, "Usuário 1")
        );

        Thread usuario2 = new Thread(
                new TarefaVenda(1, 8, "Usuário 2")
        );

        usuario1.start();
        usuario2.start();

        try {
            usuario1.join();
            usuario2.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Execução interrompida.");
            return;
        }

        System.out.println("Todas as operações foram finalizadas.");
    }
}
