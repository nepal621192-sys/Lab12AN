public class Champion extends Hero {
    private String specialMove;

    public Champion(String name, int level, String heroClass, int heroID, String specialMove) {
        super(name, level, heroClass, heroID);
        this.specialMove = specialMove;
    }

    public String getSpecialMove() {
        return specialMove;
    }

    @Override
    public String getRole() {
        return "Champion " + super.getRole();
    }

    @Override
    public int attack(int power) {
        return super.attack(power) + 5;
    }

    @Override
    public String useSpecial() {
        return getName() + " uses " + specialMove + ".";
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tSpecial: " + specialMove;
    }
}
