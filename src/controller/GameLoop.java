package controller;

import model.GameModel;
import view.GamePanel;

public class GameLoop implements Runnable {

    Thread gameThread;
    int FPS = 60;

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

    //FPS固定処理
    @Override
    public void run() {

        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if(delta >= 1) {
                model.update();
                gamePanel.repaint();
                delta--;
            }
        }
        
    }
}