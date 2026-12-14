public class GestioneBanca {
    public static void main(String[] args) {
        System.out.println("[BANCA] Apertura sportelli...\n");

        Conto primoConto = new Conto(101, 200);
        Conto secondoConto = new Conto(102, 150);

        Cliente[] correntisti = {
                new Cliente("Mariangela", primoConto, 5),
                new Cliente("Luca", primoConto, 5),
                new Cliente("Marco", primoConto, 5),
                new Cliente("Sara", secondoConto, 5),
                new Cliente("Andrea", secondoConto, 5)
        };

        for (Cliente c : correntisti) {
            c.start();
        }

        for (Cliente c : correntisti) {
            try {
                c.join();
            } catch (InterruptedException e) {
                System.err.println("[BANCA] Errore nell'attesa del thread " + c.getName());
            }
        }

        System.out.println("\n[BANCA] Operazioni terminate. Generazione estratti conto...");
        primoConto.stampaMovimenti();
        secondoConto.stampaMovimenti();

        System.out.println("\n[BANCA] Chiusura banca.");
    }
}