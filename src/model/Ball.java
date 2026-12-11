package model;

public class Ball extends Entity {

    private double vx;
    private double vy;
    private double speed;
    private int power;
    private int hp;


    public Ball(double x, double y, double radius, double speed, int power, int hp) {
        super(x, y, radius);
        this.vx = 0;
        this.vy = 0;
        this.speed = speed;
        this.power = power;
        this.hp = hp;
    }

    // あとでこの三行消す (エラーを避けるために残した)
    public Ball(double x, double y, double radius) {
        this(x, y, radius, 50.0, 100, 1000);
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
    public double getSpeed() { return speed; }
    public int getPower() { return power; }
    public int getHp() { return hp; }


    public void setVelocity(double vx, double vy) {
        this.vx = vx;
        this.vy = vy;
    }
}