package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import model.Ball;
import model.GameModel;
import model.GameListener;

public class GamePanel extends JPanel implements GameListener {

    private final GameModel model;

    public GamePanel(GameModel model){

        this.model = model;
        this.setPreferredSize(new Dimension(GameModel.GAME_WIDTH, GameModel.GAME_HEIGHT));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
    }

    //反射時のエフェクト
    @Override
    public void onWallBounce(double x, double y){

    }

    //再描画
    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.white);

        Ball ball = model.getBall();
        int x = (int)ball.getX(), y = (int)ball.getY(), r = (int)ball.getRadius();
        g2.fillOval(x - r, y - r, r * 2, r * 2);

        g2.dispose();
    }
}