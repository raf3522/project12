package controller;

import model.GameModel;
import view.GamePanel;

public class GameLoop implements Runnable {

    Thread gameThread;

    private final GameModel model;
    private final GamePanel gamePanel;

    public GameLoop(GameModel model, GamePanel gamePanel) {
        this.model = model;
        this.gamePanel = gamePanel;
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        while(gameThread != null) {

            model.update();
            gamePanel.repaint();
        }
    }
}