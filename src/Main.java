import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        //Characters
        Merchant mira = new Merchant("Mira", 4, "Health Potions");
        Hero aria = new Hero("Aria", 5, "Warrior", 1);
        Hero zed = new Hero("Zed", 3, "Mage", 2);
        Champion kai = new Champion("Kai", 9, "Mage", 4, "Meteor Storm");
        Champion rook = new Champion("Rook", 8, "Paladin", 5, "Shield Slam");

        //Heroes
        ArrayList<Hero> heroes = new ArrayList<>();
        heroes.add(aria);
        heroes.add(zed);
        heroes.add(kai);
        heroes.add(rook);

        //Merchants
        ArrayList<Merchant> merchants = new ArrayList<>();
        merchants.add(mira);

        Party party = new Party(heroes, merchants);

        //Outputs
        System.out.println("Warriors:");
        System.out.print(party.getWarriors());
        System.out.println("Mages:");
        System.out.print(party.getMages());
        System.out.println("Total attack at power 5: " + party.totalAttack(5));
        System.out.println("Special moves:");
        System.out.print(party.useSpecials());
        System.out.println("Party:");
        System.out.print(party);

        ArrayList<GameCharacter> everyone = new ArrayList<>();
        everyone.add(mira);
        everyone.add(aria);
        everyone.add(kai);

        for (GameCharacter character : everyone) {
            System.out.println(character.getName() + " the " + character.getRole() + " attacks for " + character.attack(5));
        }
    }
}
