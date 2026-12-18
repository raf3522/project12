package model;

import java.util.List;

//1セクション分の敵配置を保持するクラス
public class SectionData {

    private final List<Enemy> enemies;

    public SectionData(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    public List<Enemy> getEnemies() { return enemies; }
}
