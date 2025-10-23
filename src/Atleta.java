import java.util.Random;

public class Atleta implements Runnable {
    int numero;
    String nome;
    double tempo = 0;
    double metri = 0;
    final double LUNGHEZZAGARA = 100;


    public Atleta(int pNumero, String pNome) {
        numero = pNumero;
        nome = pNome;
    }

    @Override
    public void run() {
        Random metripercorsi = new Random();
        while (metri > LUNGHEZZAGARA) {
            metri += metripercorsi.nextDouble(10);
            System.out.println("metri percorsi");
        }
    }
}