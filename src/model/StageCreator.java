package model;

import java.util.List;

public class StageCreator {

    //ステージIDに応じた StageData を生成する
    public static StageData create(int stageId) {

        switch (stageId) {
            case 1:
                return createStage1();
            default:
                throw new IllegalArgumentException("未定義のステージIDです: " + stageId);
        }
    }

    //ステージ1
    private static StageData createStage1() {
        
        return new StageData(
            1,
            "ステージ1",
            List.of(
                //セクション1
                new SectionData(List.of(
                    EnemyCreator.create(EnemyType.ZAKO, 120.0, 280.0),
                    EnemyCreator.create(EnemyType.ZAKO, 330.0, 280.0),
                    EnemyCreator.create(EnemyType.BOSS, 225.0, 160.0)
                )),
                //セクション2
                new SectionData(List.of(
                    EnemyCreator.create(EnemyType.BOSS, 225.0, 200.0),
                    EnemyCreator.create(EnemyType.ZAKO, 100.0, 320.0),
                    EnemyCreator.create(EnemyType.ZAKO, 350.0, 320.0)
                ))
            )
        );
    }
}
