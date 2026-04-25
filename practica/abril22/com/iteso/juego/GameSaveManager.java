package practica.abril22.com.iteso.juego;

import java.util.Stack;

public class GameSaveManager {
    private String playerName;
    private Stack<String> saveHistory;

    public GameSaveManager(String playerName) {
        this.playerName = playerName;
        this.saveHistory = new Stack<>();
    }

    public void saveCheckpoint(String levelName) {
        saveHistory.push(levelName);
        System.out.println("Checkpoint guardado: " + levelName);
    }

    public String undoLastSave() {
        if (!saveHistory.isEmpty()) {
            return saveHistory.pop();
        }
        return null;
    }

    public String getCurrentCheckpoint() {
        if (!saveHistory.isEmpty()) {
            return saveHistory.peek();
        }
        return null;
    }

    public int getSaveCount() {
        return saveHistory.size();
    }

    public boolean isNewGame() {
        return saveHistory.isEmpty();
    }

    @Override
    public String toString() {
        return "Jugador: " + playerName + " | Historial: " + saveHistory.toString();
    }
}
