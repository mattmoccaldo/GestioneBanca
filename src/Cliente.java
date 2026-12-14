import java.util.Random;

class Cliente extends Thread {
    private String nome;
    private Conto conto;
    private int nOperazioni;
    private Random random;

    public Cliente(String nome, Conto conto, int nOperazioni) {
        super(nome);
        this.nome = nome;
        this.conto = conto;
        this.nOperazioni = nOperazioni;
        this.random = new Random();
    }

    @Override
    public void run() {
        for (int i = 0; i < nOperazioni; i++) {
            int somma = (random.nextInt(15) + 1) * 10;

            boolean isDeposito = random.nextBoolean();

            if (isDeposito) {
                conto.deposito(nome, somma);
            } else {
                conto.prelievo(nome, somma);
            }


            try {
                Thread.sleep(random.nextInt(200) + 50);
            } catch (InterruptedException e) {
                System.err.println("Thread " + nome + " interrotto.");
            }
        }
    }
}