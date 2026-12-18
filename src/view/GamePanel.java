package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import model.Enemy;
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

    //壁反射時のエフェクト
    @Override
    public void onWallBounce(double x, double y){
    }

    //敵接触時のエフェクト
    @Override
    public void onEnemy(double x, double y){
    }

    //再描画
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        paintEnemies(g2);
        paintBalls(g2);
        paintTurnBall(g2);
        paintArrow(g2);

        g2.dispose();
    }

    //敵の描画
    private void paintEnemies(Graphics2D g2){
        g2.setColor(Color.CYAN);
        for(Enemy enemy : model.getEnemies()){
            int x = (int) enemy.getX();
            int y = (int) enemy.getY();
            int r = (int) enemy.getRadius();
            g2.fillOval(x-r,y-r,r*2,r*2);
        }
    }

    //味方ボールの描画
    private void paintBalls(Graphics2D g2){
        g2.setColor(Color.WHITE);
        for(Ball ball : model.getBalls()){
            int x = (int) ball.getX();
            int y = (int) ball.getY();
            int r = (int) ball.getRadius();
            g2.fillOval(x-r,y-r,r*2,r*2);

        }
    }
    
    //手番ボールの強調
    private void paintTurnBall(Graphics2D g2){
        Ball nowBall = model.getNowBall();
        if(nowBall == null) {return;}

        int x = (int) nowBall.getX();
        int y = (int) nowBall.getY();
        int r = (int) nowBall.getRadius();

        g2.setColor(Color.YELLOW);
        g2.drawOval(x - r - 3, y - r - 3, (r + 3) * 2, (r + 3) * 2);
    }

    //引っ張り矢印の描写
    private void paintArrow(Graphics2D g2){
        Ball nowBall = model.getNowBall();
        if (nowBall == null){return;}

        //引っ張っている場合のみ矢印を書く
        if(model.isDragging()){
            //矢印を引きたい角度,大きさの決定
            double dx = model.getStartX() - model.getCurrentX();
            double dy = model.getStartY() - model.getCurrentY();
            double angle = Math.atan2(dy, dx);
            double dist = dx * dx + dy * dy;
            int length = (int) Math.min(Math.sqrt(dist), 120.0);


            Graphics2D gn = (Graphics2D) g2.create();
            gn.translate(nowBall.getX() , nowBall.getY());
            gn.rotate(angle);

            gn.setColor(Color.RED);
            if(length >= 25.0) {
                gn.fillRect(0, -4, length, 8);

                gn.translate(length, 0);
                gn.rotate(Math.PI * 5 / 6);
                gn.fillRect(0, -4, 30, 8);

                gn.rotate(Math.PI / 3);
                gn.fillRect(0, -4, 30, 8);

                gn.rotate(Math.PI * 5 / 6);
                gn.translate(-length, 0);
                gn.rotate(Math.PI);
                gn.fillRect(0, -4, (length - 20) / 2, 8);
            }

            gn.dispose();
        }
    }
}