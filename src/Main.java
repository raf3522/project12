import javax.swing.JFrame;

import controller.GameLoop;
import model.GameModel;
import view.GamePanel;
import controller.KeyHandler;
import controller.MouseHandler;

public class Main {
    
    public static void main(String[] args) {

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Monster Strike");

        GameModel model = new GameModel();

        GamePanel gamePanel = new GamePanel(model);
        window.add(gamePanel);
  
        //キー入力，マウス入力の受け取り
        KeyHandler keyHandler = new KeyHandler(model);
        gamePanel.addKeyListener(keyHandler);

        MouseHandler mouseHandler = new MouseHandler(model);
        gamePanel.addMouseListener(mouseHandler);
        gamePanel.addMouseMotionListener(mouseHandler);

        //通知先の追加
        model.addListener(gamePanel);

        gamePanel.setFocusable(true);

        //画面サイズ，場所の固定
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        GameLoop gameLoop = new GameLoop(model, gamePanel);//ゲーム処理
        gameLoop.startGameThread();
    }
}