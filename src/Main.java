import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        // Variables
        Merchant mira = new Merchant("Mira", 4, "Health Potions");
        Merchant grub = new Merchant("Grub", -2, "Rusty Keys");
        Hero aria = new Hero("Aria", 5, "Warrior", 1);
        Hero zed = new Hero("Zed", 3, "Mage", 2);
        Hero bo = new Hero("Bo", 2, "Ninja", 3);
        Champion kai = new Champion("Kai", 9, "Mage", 4, "Meteor Storm");
        Champion rook = new Champion("Rook", 8, "Paladin", 5, "Shield Slam");
        ArrayList<Hero> heroes = new ArrayList<>();
        heroes.add(aria);
        heroes.add(zed);
        heroes.add(kai);
        heroes.add(rook);
        ArrayList<Merchant> merchants = new ArrayList<Merchant>();
        merchants.add(mira);
        Party party = new Party(heroes, merchants);

        /*
        Error Code:
        GameCharacter g = mira;
        System.out.println(g.getItem());
        */

        // Tests 1 - 8
        System.out.println("Tests 1 - 8: -------------------------------------------------");
        System.out.println(mira.getName());
        System.out.println(mira.getLevel());
        System.out.println(grub.getLevel());
        System.out.println(mira.getRole());
        System.out.println(mira.attack(5));
        System.out.println(mira.attack(0));
        System.out.println(mira.attack(15));
        System.out.println(mira);
        GameCharacter g = mira;

        // Tests 10 - 17
        System.out.println("\nTests 10 - 17: ------------------------------------------------");
        System.out.println(aria.getHeroId());
        System.out.println(zed.getHeroId());
        System.out.println(bo.getHeroClass());
        System.out.println(zed.getRole());
        System.out.println(aria.attack(5));
        System.out.println(aria.attack(-3));
        System.out.println(aria);
        System.out.println(bo);

        // Tests 18 - 25
        System.out.println("\nTests 18 - 25: ------------------------------------------------");
        System.out.println(kai.getHeroId());
        System.out.println(rook.getHeroClass());
        System.out.println(kai.getRole());
        System.out.println(kai.attack(5));
        System.out.println(kai.attack(99));
        System.out.println(kai.useSpecial());
        System.out.println(kai);
        System.out.println(rook);

        // Tests 26 - 31
        System.out.println("\nTests 26 - 31: ------------------------------------------------");
        System.out.print(party.getWarriors());
        System.out.print(party.getMages());
        System.out.println(party.totalAttack(5));
        System.out.print(party.useSpecials());
        System.out.print(party);
        ArrayList<GameCharacter> everyone =
                new ArrayList<GameCharacter>();
        everyone.add(mira);
        everyone.add(aria);
        everyone.add(kai);
        for (GameCharacter c : everyone) {
            System.out.println(c.getName()
                    + " the " + c.getRole()
                    + " attacks for "
                    + c.attack(5));
        }
    }
}