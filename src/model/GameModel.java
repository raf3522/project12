package model;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    //画面サイズ
    public static final int GAME_WIDTH = 450;
    public static final int GAME_HEIGHT = 800;

    public static final int FIELD_LEFT = 10;
    public static final int FIELD_RIGHT = 440;
    public static final int FIELD_TOP = 20;
    public static final int FIELD_BOTTOM = 700;

    private int nowIndex = 0;//今どのボールを操作するのか

    private boolean isDragging = false;
    private double startX, startY;
    private double currentX, currentY;
    enum GameState {AIM, MOV}//ボールをエイミングしているか，ボールが動いているか状態管理に利用．
    private GameState state = GameState.AIM;//始めはエイミングから．

    private final List<Ball> balls = new ArrayList<>();
    private final List<Enemy> enemies = new ArrayList<>();

    private StageData nowStage;
    private int nowSectionIndex = 0;

    private final List<GameListener> listeners = new ArrayList<>();//イベント発生時の通知先をまとめる

    public GameModel() {
        for(int i = 0; i < 4; i++) balls.add(new Ball(75.0 + 100.0 * i, FIELD_BOTTOM - 70.0, 25.0, 40.0, 1000, 100));
        loadStage(StageCreator.create(1));
    }

    //ステージ情報を読み込む
    public void loadStage(StageData stage) {
        this.nowStage = stage;
        this.nowSectionIndex = 0;
        loadSection(nowSectionIndex);
    }

    //指定セクションの敵を盤面に配置する
    private void loadSection(int index) {
        enemies.clear();
        if(nowStage == null || index < 0 || index >= nowStage.getSectionCount()) {
            return;
        }
        enemies.addAll(nowStage.getSection(index).getEnemies());
    }

    //リスナー追加，組み立てはMain
    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    //壁判定時の通知
    private void notifyWallBounce(double x, double y) {
        for(GameListener l : listeners) {
            l.onWallBounce(x, y);
        }
    }

    //敵接触時の通知
    private void notifyOnEnemy(double x, double y) {
        for(GameListener l : listeners) {
            l.onEnemy(x, y);
        }
    }

    public void update() {
        if(state != GameState.MOV) return;//動いていないなら更新はいらない．
        boolean checkStopBall = true;//ボールがすべて停止状態か判定する．
        for(Ball ball : balls){
            ball.update();
            checkWall(ball);
            for(Enemy enemy : enemies) {
                checkOnEnemy(ball, enemy);
            }
            if(ball.isMoving()) checkStopBall = false;
        }
        //もしボールがすべて停止しているのなら状態をAIMに変え，手番のモンスターを次に移す．
        if(checkStopBall) {
            state = GameState.AIM;
            nowIndex = (nowIndex + 1) % balls.size();
            if(enemies.isEmpty()) {
                nowSectionIndex ++;
                loadSection(nowSectionIndex);
                for(Ball ball :balls) ball.update();
            }
        }

        enemies.removeIf(Enemy::dead);
    }

    //マウスを押したとき
    public void onMousePressed(double x, double y){
        if(state != GameState.AIM){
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
        if(dx*dx + dy*dy < 25.0 * 25.0){
            return;
        }


        double speed = getNowBall().getSpeed();
        double angle = Math.atan2(dy,dx);
        double vx = speed * Math.cos(angle);
        double vy = speed * Math.sin(angle);

        Ball nowBall = balls.get(nowIndex);
        nowBall.setVelocity(vx, vy);
        state = GameState.MOV;//ボールが動いている状態に変更．

    }

    //壁との衝突判定
    private void checkWall(Ball ball) {
        
        double x = ball.getX(), y = ball.getY(), r = ball.getRadius();

        if(x < FIELD_LEFT + r){
            ball.setX(FIELD_LEFT + r);
            ball.reverseVx();
            notifyWallBounce(FIELD_LEFT, y);
        }
        else if(x > FIELD_RIGHT - r){
            ball.setX(FIELD_RIGHT - r);
            ball.reverseVx();
            notifyWallBounce(FIELD_RIGHT, y);
        }
        if(y < FIELD_TOP + r){
            ball.setY(FIELD_TOP + r);
            ball.reverseVy();
            notifyWallBounce(x, FIELD_TOP);
        }
        else if(y > FIELD_BOTTOM - r){
            ball.setY(FIELD_BOTTOM - r);
            ball.reverseVy();
            notifyWallBounce(x, FIELD_BOTTOM);
        }
    }

    //敵との衝突判定
    private void checkOnEnemy(Ball ball, Enemy enemy) {

        double bx = ball.getX(), by = ball.getY(), br = ball.getRadius(); //ボールの情報
        double ex = enemy.getX(), ey = enemy.getY(), er = enemy.getRadius(); //敵の情報

        double dx = bx - ex, dy = by - ey; 

        double dist = (bx - ex) * (bx - ex) + (by - ey) * (by - ey); //中心距離の二乗
        if(dist >= (br + er) * (br + er)) return;//衝突していないなら終了
        double angle = Math.atan2(dy,dx);
        //衝突した座標
        double colX = ex + (br + er) * Math.cos(angle);
        double colY = ey + (br + er) * Math.sin(angle);
        ball.setX(colX); ball.setY(colY);//めり込みを戻す

        double vx = ball.getVx(), vy = ball.getVy();
        double dot = vx * Math.cos(angle) + vy * Math.sin(angle);
        if (dot < 0) {
            double bounce = 0.98; //接触時減速
            double newVx = (vx - 2.0 * dot * Math.cos(angle)) * bounce;
            double newVy = (vy - 2.0 * dot * Math.sin(angle)) * bounce;
            ball.setVelocity(newVx, newVy);
            enemy.onDameged(ball.getPower());//ダメージを与える

            notifyOnEnemy(ex + er * Math.cos(angle), ey + er * Math.sin(angle));
        }
    }

    public Ball getNowBall() { return balls.get(nowIndex); }
    public List<Ball> getBalls() { return balls; }

    public List<Enemy> getEnemies() { return enemies; }

    public boolean isDragging() { return isDragging; }
    public double getStartX() { return startX; }
    public double getStartY() { return startY; }
    public double getCurrentX() { return currentX; }
    public double getCurrentY() { return currentY; }

}