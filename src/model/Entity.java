package model;

//画面上の物体の共通クラス，位置と大きさのみ
public abstract class Entity {

    protected double x;
    protected double y;
    protected double size;

    public Entity (double x, double y, double size){

        this.x = x;
        this.y = y;
        this.size = size;
    }

    public abstract void update();

    public double getX() {return x;}
    public double getY() {return y;}
    public double getSize() {return size;}
}