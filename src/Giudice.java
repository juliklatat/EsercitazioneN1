import java.util.ArrayList;


public class Giudice extends Thread {
    static ArrayList<Atleta> atleti = new ArrayList<>();
    static ArrayList<Atleta> podio = new ArrayList<>();
    static ArrayList<Thread> atletithread = new ArrayList<>();

    private Giudice() { }


    public static void aggiungimi(Atleta a) {
        atleti.add(a);
    }


    public static void finito(Atleta a) {
        podio.add(a);
        if (podio.size() == atleti.size()) Giudice.fineGara();
    }


    public static void fineGara() {
        System.out.println("Gara Terminata!!!!\n Ecco il Podio:");
        System.out.println("medaglia d'oro: " + podio.get(0).nome);
        System.out.println("medaglia d'argento: " + podio.get(1).nome);
        System.out.println("medaglia di bronzo: " + podio.get(2).nome);
    }


    public static void avviaGara() {
       /* for (int i = 3; i > 0; i--) {
            System.out.println(" " + i);
            try {   Thread.currentThread().sleep(1000); }
            catch (InterruptedException e) { System.err.println("Errore sleep"); }
        }*/


        System.out.println("VIA!!!");


        for (Atleta a : atleti) {
            atletithread.add(new Thread(a));
            atletithread.getLast().start();
        }

        aspettaIThread();
    }
    public static void aspettaIThread(){
        for (Thread t : atletithread) {
            t.join();
        }
    }
}

