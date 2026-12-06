package model;

//画面上の物体の共通クラス，位置と大きさのみ
public abstract class Entity {

    protected double x;
    protected double y;
    protected double radius;

    public Entity (double x, double y, double radius){

        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public void setX(double x) {this.x = x;}
    public void setY(double y) {this.y = y;}

    public abstract void update();

    public double getX() {return x;}
    public double getY() {return y;}
    public double getRadius() {return radius;}
}