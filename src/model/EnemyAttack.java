package model;

public class EnemyAttack {

    private final AttackType type;
    private final int power;
    private int maxTurn;
    private int nowTurn;

    public EnemyAttack(AttackType type, int power, int firstTurn, int maxTurn) {
        this.type = type;
        this.power = power;
        this.nowTurn = firstTurn;
        this.maxTurn = maxTurn;
    }

    public AttackType getType() { return type; }
    public int getPower() { return power; }
    public int getNowTurn() { return nowTurn; }

}
