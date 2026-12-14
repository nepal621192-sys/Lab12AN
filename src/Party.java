import java.util.ArrayList;
import java.util.jar.JarEntry;

public class Party {
    private ArrayList<Hero> heroes;
    private ArrayList<Merchant> merchants;

    public Party(ArrayList<Hero> heroes, ArrayList<Merchant> merchants) {
        this.heroes = heroes;
        this.merchants = merchants;
    }

    public String getWarriors() {
        String result = "";

        for (Hero hero : heroes) {
            if (hero.getHeroClass().equals("Warrior")) {
                result += hero + "\n";
            }
        }

        return result;
    }

    public String getMages() {
        String result = "";

        for (Hero hero : heroes) {
            if (hero.getHeroClass().equals("Mage")) {
                result += hero + "\n";
            }
        }

        return result;
    }

    public int totalAttack(int power) {
        int total = 0;

        for (Hero hero : heroes) {
            total += hero.attack(power);
        }

        return total;
    }

    public String useSpecials() {
        String result = "";

        for (Hero hero : heroes) {
            result += hero.useSpecial() + "\n";
        }

        return result;
    }

    public String toString() {
        String result = "HEROS\n";

        for (Hero hero : heroes) {
            result += hero + "\n";
        }

        result += "MERCHANTS\n";

        for (Merchant merchant : merchants) {
            result += merchant + "\n";
        }

        return result;
    }
}
