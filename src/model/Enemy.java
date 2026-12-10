package model;

import java.util.List;

public class Enemy extends Entity {

    private int defHp;
    private int hp;
    private List<EnemyAttack> attacks;

    public Enemy(double x, double y, double radius, int defHp, List<EnemyAttack> attacks) {
        super(x, y, radius);
    }

    @Override
    public void update() {

    }
}
