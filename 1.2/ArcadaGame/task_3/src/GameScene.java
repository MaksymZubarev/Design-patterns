import java.util.ArrayList;
import java.util.List;

public class GameScene {
    private final String level;
    private final List<Monster> monsters = new ArrayList<>();

    public GameScene(String level) {
        this.level = level;
    }

    public void addMonster(MonsterType type) {
        monsters.add(MonsterFactory.createMonster(type, level));
    }

    public void start() {
        monsters.forEach(Monster::shoot);
    }
}