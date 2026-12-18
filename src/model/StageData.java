package model;

import java.util.List;

//1ステージ全体の情報を保持するクラス
public class StageData {

    private final int stageId;
    private final String stageName;
    private final List<SectionData> sections;

    public StageData(int stageId, String stageName, List<SectionData> sections) {
        
        this.stageId = stageId;
        this.stageName = stageName;
        this.sections = sections;
    }

    public int getStageId() { return stageId; }
    public String getStageName() { return stageName; }
    public int getSectionCount() { return sections.size(); }
    public SectionData getSection(int index) { return sections.get(index); }
}
