package model;

public class GameModel {

    private final Ball ball;

    public GameModel() {
        this.ball = new Ball(200.0, 600.0, 50.0);
    }

    public void update() {
        ball.update();
    }

    public Ball getBall() {
        return ball;
    }
}