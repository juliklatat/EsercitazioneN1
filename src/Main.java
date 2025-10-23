public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Gara atletica");
        Atleta a1 = new Atleta(67, "Gamboni");
        Atleta a2 = new Atleta(41, "Auci");
        Thread ta2 = new Thread(a2);
        Thread ta1 = new Thread(a1);

        for (int i = 3; i > 0; i--){
            System.out.println("inizio gara in " +i);
        }

        ta1.join();
        ta2.join();
        ta1.start();
        ta2.start();

    }
}


ATleta:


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




