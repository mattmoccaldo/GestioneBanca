import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

class Conto {
    private int idConto;
    protected int saldo;
    private List<String> storicoMovimenti;


    public Conto(int idConto, int saldo) {
        this.idConto = idConto;
        this.saldo = saldo;
        this.storicoMovimenti = new ArrayList<>();
        storicoMovimenti.add("Conto #" + idConto + " aperto con saldo iniziale: " + saldo + "€");
    }


    synchronized int getSaldo() {
        return saldo;
    }


    synchronized void deposito(String nomeCliente, int somma) {
        saldo += somma;
        String log = "[Conto " + idConto + "] " + nomeCliente + " -> Deposito: +" + somma + "€ | Saldo attuale: " + saldo + "€";
        storicoMovimenti.add(log);
        System.out.println(log);
    }

    synchronized void prelievo(String nomeCliente, int somma) {
        if (saldo >= somma) {
            saldo -= somma;
            String log = "[Conto " + idConto + "] " + nomeCliente + " -> Prelievo: -" + somma + "€ | Saldo attuale: " + saldo + "€";
            storicoMovimenti.add(log);
            System.out.println(log);
        } else {
            String log = "[Conto " + idConto + "] " + nomeCliente + " -> Prelievo NEGATO (" + somma + "€) | Saldo insufficiente: " + saldo + "€";
            storicoMovimenti.add(log);
            System.out.println(log);
        }
    }

    synchronized void stampaMovimenti() {
        String nomeFile = "movimenti_conto_" + idConto + ".txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {
            writer.println("=== ESTRATTO CONTO #" + idConto + " ===");
            for (String movimento : storicoMovimenti) {
                writer.println(movimento);
            }
            writer.println("=== SALDO FINALE: " + saldo + "€ ===");
            System.out.println(">> Storico salvato correttamente nel file: " + nomeFile);
        } catch (IOException e) {
            System.err.println("Errore durante il salvataggio del file per il conto " + idConto + ": " + e.getMessage());
        }
    }
}