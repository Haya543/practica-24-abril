package practica.abril22.com.crunchyroll.streaming;

import java.util.PriorityQueue;

public class CrunchyRollApp {
    public static void main(String[] args) {
        PriorityQueue<Anime> myWatchlist = new PriorityQueue<>();

        Anime a1 = new Anime("One Piece", "Shonen", 10);
        Anime a2 = new Anime("Jujutsu Kaisen", "Action", 1);
        Anime a3 = new Anime("Spy x Family", "Comedy", 5);

        myWatchlist.add(a1);
        myWatchlist.add(a2);
        myWatchlist.add(a3);

        System.out.println("=== Simulación de Streaming ===");
        while (!myWatchlist.isEmpty()) {
            Anime nextAnime = myWatchlist.poll();
            System.out.println("Now Streaming: " + nextAnime.getTitle() +
                    " (Priority: " + nextAnime.getPriorityLevel() + ")");
        }

        System.out.println("\n=== Verificación de Duplicados ===");
        Anime a4 = new Anime("One Piece", "Shonen", 2);

        if (a1.equals(a4)) {
            System.out.println("Anime already in database, updating priority...");
            a1.setPriorityLevel(a4.getPriorityLevel());
            System.out.println("Priority updated to: " + a1.getPriorityLevel());
        }
    }
}