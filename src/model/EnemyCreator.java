package model;

import java.util.List;

public class EnemyCreator {

    public static Enemy create(EnemyType type, double x, double y) {
        
        switch (type) {
            case ZAKO:  //半径体力攻撃力ターン数など仮の数字
                return new Enemy (
                    x, y, 25.0, 500,
                    List.of(
                        new EnemyAttack(AttackType.NORMAL, 100, 2, 3)
                )   
            );
            case BOSS:
                return new Enemy (
                    x, y, 50.0, 3000,
                    List.of(
                        new EnemyAttack(AttackType.NORMAL, 200, 1, 2),
                        new EnemyAttack(AttackType.LASER, 500, 4, 4)
                    )
                );
            default:
                throw new IllegalArgumentException("未定義の敵タイプです: " + type);
        }
    }
}
