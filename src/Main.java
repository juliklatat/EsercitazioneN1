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

