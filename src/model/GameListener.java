package model;

//イベント通知インターフェース
public interface GameListener {

    void onWallBounce(double x, double y);
}