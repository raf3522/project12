package model;

private boolean isDragging = false;
private double startX, startY;
private double currentX, currentY;


public class GameModel {

    private final Ball ball;

    public GameModel() {
        this.ball = new Ball(200.0, 600.0, 50.0);
    }

    public void update() {
        ball.update();
    }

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

        double speed = 15.0;
        double angle = Math.atan2(dy,dx);
        double vx = speed * Math.cos(angle);
        double vy = speed * Math.sin(angle);

        ball.setVelocity(vx, vy);

    }


    public Ball getBall() {
        return ball;
    }



}