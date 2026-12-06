package model;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    //画面サイズ
    public static final int GAME_WIDTH = 450;
    public static final int GAME_HEIGHT = 800;

    private boolean isDragging = false;
    private double startX, startY;
    private double currentX, currentY;

    private final Ball ball;

    private final List<GameListener> listeners = new ArrayList<>();//イベント発生時の通知先をまとめる

    public GameModel() {
        this.ball = new Ball(225.0, 625.0, 25.0);
    }

    //リスナー追加，組み立てはMain
    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    //壁判定時の通知
    private void notifyWallBounce(double x, double y){
        for(GameListener l : listeners) {
            l.onWallBounce(x, y);
        }
    }

    public void update() {
        ball.update();
        checkWall(ball);
    }

    //マウスを押したとき
    public void onMousePressed(double x, double y){
        if(ball.isMoving()){
            return;
        }

        isDragging = true;
        startX = x;
        startY = y;
        currentX = x;
        currentY = y;
    }

    //ドラッグ中
    public void onMouseDragged(double x, double y){
        if(!isDragging){
            return;
        }
        currentX = x;
        currentY = y;
    }

    //離した時
    public void onMouseReleased(double x, double y){
        if(!isDragging){
            return;
        }
        isDragging = false;

        //引っ張った方向と逆向きの差分ベクトル
        double dx = startX - x;
        double dy = startY - y;

        //ほとんど引っ張ってない時は発射しない
        if(dx*dx + dy*dy < 10.0){
            return;
        }


        double speed = 50.0;
        double angle = Math.atan2(dy,dx);
        double vx = speed * Math.cos(angle);
        double vy = speed * Math.sin(angle);

        ball.setVelocity(vx, vy);

    }

    private void checkWall(Ball ball) {
        
        double x = ball.getX(), y = ball.getY(), r = ball.getRadius();

        if(x < r){
            ball.setX(r);
            ball.reverseVx();
            notifyWallBounce(0, y);
        }
        else if(x > GAME_WIDTH - r ){
            ball.setX(GAME_WIDTH - r);
            ball.reverseVx();
            notifyWallBounce(GAME_WIDTH, y);
        }
        if(y < r){
            ball.setY(r);
            ball.reverseVy();
            notifyWallBounce(x, 0);
        }
        else if(y > GAME_HEIGHT - r){
            ball.setY(GAME_HEIGHT - r);
            ball.reverseVy();
            notifyWallBounce(x, GAME_HEIGHT);
        }
    }

    public Ball getBall() {
        return ball;
    }

    public boolean isDragging() { return isDragging; }
    public double getStartX() { return startX; }
    public double getStartY() { return startY; }
    public double getCurrentX() { return currentX; }
    public double getCurrentY() { return currentY; }

}