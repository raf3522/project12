package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import model.Ball;
import model.GameModel;

public class GamePanel extends JPanel {

    //ゲームサイズ
    final int screenWidth = 450;
    final int screenHeight = 800;

    private final GameModel model;

    public GamePanel(GameModel model){

        this.model = model;
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
    }

    //再描画
    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.white);

        Ball ball = model.getBall();
        g2.fillOval(
            (int)ball.getX(),
            (int)ball.getY(),
            (int)ball.getSize(),
            (int)ball.getSize()
        );
        
        g2.dispose();
    }
}