package model;

import java.util.List;

public class Enemy extends Entity {

    private int defHp;
    private int hp;
    private List<EnemyAttack> attacks;

    public Enemy(double x, double y, double radius, int defHp, List<EnemyAttack> attacks) {
        super(x, y, radius);
        this.defHp = defHp;
        this.hp = defHp;
        this.attacks = attacks;
    }

    @Override
    public void update() {

    }

    //ダメージを与える
    public void onDameged(int power) {

        this.hp -= power;
    }
    
    public boolean dead() {

        if(hp <= 0) return true;
        else return false;
    }


    public int getDefHp() { return defHp; }
    public int getHp() { return hp; }
    public List<EnemyAttack> getAttacks() { return attacks; }
}
