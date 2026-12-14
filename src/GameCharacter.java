public class GameCharacter {
    private String name;
    private int level;

    public GameCharacter(String name, int level) {
        this.name = name;
        this.level = Math.max(level, 1);
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int attack(int power) {
        int boundPower = Math.max(1, Math.min(10, power));
        return boundPower * 2;
    }

    public String getRole() {
        return "Adventurer";
    }

    @Override
    public String toString() {
        return (name + "(Lvl: " + level + ") - " + getRole());
    }
}