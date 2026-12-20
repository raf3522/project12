package controller;

import java.awt.CardLayout;
import javax.swing.JPanel;

import model.GameModel;
import view.GamePanel;

import model.StageCreator;
import model.StageData;


public class SceneController {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel container = new JPanel(cardLayout);

    private GameModel model;
    private GamePanel gamePanel;
    private GameLoop gameLoop;

    public SceneController() {
        model = new GameModel();
        gamePanel = new GamePanel(model);

        KeyHandler keyHandler = new KeyHandler(model);
        gamePanel.addKeyListener(keyHandler);

        MouseHandler mouseHandler = new MouseHandler(model);
        gamePanel.addMouseListener(mouseHandler);
        gamePanel.addMouseMotionListener(mouseHandler);

        model.addListener(gamePanel);
        gamePanel.setFocusable(true);

        container.add(gamePanel, "BATTLE");
        cardLayout.show(container, "BATTLE");
    }

    public JPanel getContainer() {
        return container;
    }

    //タイトル画面へ遷移
    public void showTitle() {
    }

    //ステージ選択画面へ遷移
    public void showStageSelect() {

    }

    //指定ステージでバトル開始
    public void startBattle(int stageId) {
        StageData stage = StageCreator.create(stageId);
        model.loadStage(stage);

        cardLayout.show(container, "BATTLE");
        gamePanel.requestFocusInWindow();

        if(gameLoop == null){
            gameLoop = new GameLoop(model, gamePanel);
            gameLoop.startGameThread();
        }

    }
}
