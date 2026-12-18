package controller;

import java.awt.CardLayout;
import javax.swing.JPanel;

import model.GameModel;
import view.GamePanel;


public class SceneController {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel container = new JPanel(cardLayout);

    private GameModel model;
    private GamePanel gamePanel;
    private GameLoop gameLoop;

    public SceneController() {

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

    }
}
