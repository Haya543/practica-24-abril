package practica.abril22.com.iteso.juego;

public class TestGameStack {
    public static void main(String[] args) {
        GameSaveManager gm = new GameSaveManager("Link");

        gm.saveCheckpoint("Bosque Inicio");
        gm.saveCheckpoint("Mazmorra Principal");
        gm.saveCheckpoint("Sala del Jefe");

        System.out.println("Ubicación actual: " + gm.getCurrentCheckpoint());

        String lostProgress = gm.undoLastSave();
        System.out.println("Regresando... Se perdió el progreso de: " + lostProgress);

        System.out.println("Reapareciste en: " + gm.getCurrentCheckpoint());
        System.out.println("Checkpoints restantes: " + gm.getSaveCount());
        System.out.println(gm);
    }
}
