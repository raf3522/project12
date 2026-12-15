package model;

//イベント通知インターフェース
public interface GameListener {

    void onWallBounce(double x, double y);//壁接触時の通知
    void onEnemy(double x, double y);//敵接触時の通知
}