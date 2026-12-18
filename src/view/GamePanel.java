package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import model.Enemy;
import model.Ball;
import model.GameModel;
import model.GameListener;

public class GamePanel extends JPanel implements GameListener {

    private final GameModel model;
    private final BufferedImage[] ballImages;
    private BufferedImage zakoImage;
    private BufferedImage bossImage;

    public GamePanel(GameModel model){
        this.model = model;
        this.setPreferredSize(new Dimension(GameModel.GAME_WIDTH, GameModel.GAME_HEIGHT));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        //味方のポール4枚の画像を読み込み
        String[] imagePaths = {
            "res/images/player1_ball.png",
            "res/images/player2_ball.png",
            "res/images/player3_ball.png",
            "res/images/player4_ball.png"
        };
        ballImages = new BufferedImage[imagePaths.length];

        for(int i = 0; i < imagePaths.length; i++){
            try {
                ballImages[i] = ImageIO.read(new File(imagePaths[i]));
            } catch (IOException e) {
                System.err.println("ボール画像の読み込みに失敗しました (" + imagePaths[i] + "): " + e.getMessage());
            }
        }

        //雑魚敵の画像を読み込み
        String zakoPath = "res/images/enemy_zako_stand.png";
        try {
            zakoImage = ImageIO.read(new File(zakoPath));
        } catch (IOException e) {
            System.err.println("雑魚画像の読み込みに失敗しました (" + zakoPath + "): " + e.getMessage());
        }

        //ボス敵の画像を読み込み
        String bossPath = "res/images/enemy_boss_stand.png";
        try {
            bossImage = ImageIO.read(new File(bossPath));
        } catch (IOException e) {
            System.err.println("ボス画像の読み込みに失敗しました (" + bossPath + "): " + e.getMessage());
        }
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

        int fieldX = GameModel.FIELD_LEFT;
        int fieldY = GameModel.FIELD_TOP;
        int fieldW = GameModel.FIELD_RIGHT - GameModel.FIELD_LEFT;
        int fieldH = GameModel.FIELD_BOTTOM - GameModel.FIELD_TOP;

        g2.setColor(new Color(30,30,40));
        g2.fillRect(fieldX, fieldY, fieldW, fieldH);
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawRect(fieldX, fieldY, fieldW, fieldH);

        int sideX = GameModel.FIELD_RIGHT + 10;
        if (GameModel.GAME_WIDTH > sideX + 10) {
            g2.setColor(new Color(20, 20, 25));
            g2.fillRect(sideX, fieldY, GameModel.GAME_WIDTH - sideX - 10, fieldH);
            g2.setColor(Color.GRAY);
            g2.drawRect(sideX, fieldY, GameModel.GAME_WIDTH - sideX - 10, fieldH);
        }

        paintEnemies(g2);
        paintBalls(g2);
        paintTurnBall(g2);
        paintArrow(g2);

        // 下部UIエリアと味方の体力バー（仮数値で表示）
        int bottomY = GameModel.FIELD_BOTTOM + 5;
        int bottomH = Math.max(0, GameModel.GAME_HEIGHT - bottomY - 5);
        g2.setColor(new Color(20, 20, 25));
        g2.fillRect(fieldX, bottomY, fieldW, bottomH);
        g2.setColor(Color.GRAY);
        g2.drawRect(fieldX, bottomY, fieldW, bottomH);

        int playerMaxHp = 10000;
        int playerHp = 7500;
        double hpRatio = Math.max(0.0, Math.min(1.0, (double) playerHp / playerMaxHp));
        int hpBarX = fieldX + 10;
        int hpBarY = GameModel.FIELD_BOTTOM + 26;
        int hpBarW = fieldW - 20;
        int hpBarH = 14;

        g2.setColor(Color.WHITE);
        g2.drawString("HP " + playerHp + " / " + playerMaxHp, hpBarX, GameModel.FIELD_BOTTOM + 20);
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(hpBarX, hpBarY, hpBarW, hpBarH);
        g2.setColor(Color.GREEN);
        g2.fillRect(hpBarX, hpBarY, (int) (hpBarW * hpRatio), hpBarH);
        g2.setColor(Color.WHITE);
        g2.drawRect(hpBarX, hpBarY, hpBarW, hpBarH);

        g2.dispose();
    }

    //敵の描画
    private void paintEnemies(Graphics2D g2){
        g2.setColor(Color.CYAN);
        for(Enemy enemy : model.getEnemies()){
            int x = (int) enemy.getX();
            int y = (int) enemy.getY();
            int r = (int) enemy.getRadius();

            // 暫定的に半径でボスか雑魚かを判定（例：45以上をボス扱い。必要なら getDefHp() のしきい値に変更）
            boolean isBoss = r >= 45;
            BufferedImage img = isBoss ? bossImage : zakoImage;

            if (img != null) {
                g2.drawImage(img, x - r, y - r, r * 2, r * 2, this);
            } else {
                g2.setColor(isBoss ? Color.MAGENTA : Color.CYAN);
                g2.fillOval(x - r, y - r, r * 2, r * 2);
            }

            // 最大体力と残り体力のバーを敵の真下に描画
            int maxHp = enemy.getDefHp();
            int hp = enemy.getHp();
            double hpRatio = (maxHp > 0) ? Math.max(0.0, Math.min(1.0, (double) hp / maxHp)) : 0.0;

            int barW = Math.max(r * 2, 40);
            int barH = 8;
            int barX = x - barW / 2;
            int barY = y + r + 5;

            g2.setColor(Color.DARK_GRAY);
            g2.fillRect(barX, barY, barW, barH);
            g2.setColor(Color.GREEN);
            g2.fillRect(barX, barY, (int) (barW * hpRatio), barH);
            g2.setColor(Color.WHITE);
            g2.drawRect(barX, barY, barW, barH);
        }
    }

    //味方ボールの描画
    private void paintBalls(Graphics2D g2){
        List<Ball> balls = model.getBalls();
        for(int i = 0; i < balls.size(); i++){
            Ball ball = balls.get(i);
            int x = (int) ball.getX();
            int y = (int) ball.getY();
            int r = (int) ball.getRadius();
            
            BufferedImage img = (i < ballImages.length) ? ballImages[i] : null;
            if (img != null) {
                g2.drawImage(img, x - r, y - r, r * 2, r * 2, this);
            } else {
                g2.setColor(Color.WHITE);
                g2.fillOval(x - r, y - r, r * 2, r * 2);
            }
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