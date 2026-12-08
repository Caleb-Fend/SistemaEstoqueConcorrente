package br.com.caleb.estoque;

public class TarefaEstoque implements Runnable {

    private final String nomeUsuario;

    public TarefaEstoque(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    @Override
    public void run() {

        System.out.println(nomeUsuario + " iniciou uma operação.");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(nomeUsuario + " teve sua execução interrompida.");
            return;
        }

        System.out.println(nomeUsuario + " finalizou a operação.");
    }
}
