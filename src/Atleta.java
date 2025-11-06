
import java.util.Random;

public class Atleta implements Runnable {
    int numero;
    String nome;
    double tempo = 0;
    double metri = 0;
    int lunghezzaGara = 100;

    public Atleta(int fieldNumero, String fieldNome) {
        numero = fieldNumero;
        nome = fieldNome;

    }
    @Override
    public void run() {
        Random random = new Random();
        try {
            while (metri < lunghezzaGara) {
                double passo = random.nextDouble(10);
                metri += passo;
                System.out.println(nome + " (Atleta " + numero + ") ha percorso " + String.format("%.2f", metri) + " metri.");
                Thread.sleep(1000);
            }
            System.out.println(nome + " (Atleta " + numero + ") ha FINITO la gara!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(nome + " è stato interrotto.");
        }
    }
}




