package model;

public class Ball extends Entity {

    private double vx;
    private double vy;

    public Ball(double x, double y, double size) {
        super(x, y, size);
        this.vx = 0;
        this.vy = 0;
    }

    @Override
    public void update() {
    }

    public double getVx() { return vx; }
    public double getVy() { return vy; }
    public void setVelocity(double vx, double vy) {
        this.vx = vx;
        this.vy = vy;
    }
}