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
        x += vx;
        y += vy;
        vx *= 0.98;
        vy *= 0.98;

        if(vx*vx + vy*vy <= 0.005){
            vx = 0;
            vy = 0;
        }
    }

    public boolean isMoving() {
        if(vx != 0 || vy != 0){
            return true;
        } else {
            return false;
        }
    }

    //方向反転，壁で跳ね返ったときに使う
    public void reverseVx() {this.vx = -this.vx;}
    public void reverseVy() {this.vy = -this.vy;}

    public double getVx() { return vx; }
    public double getVy() { return vy; }
    public void setVelocity(double vx, double vy) {
        this.vx = vx;
        this.vy = vy;
    }
}