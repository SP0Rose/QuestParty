import java.util.ArrayList;

public class Party {
    // Fields
    private ArrayList<Hero> heroes;
    private ArrayList<Merchant> merchants;

    // Constructor
    public Party(ArrayList<Hero> heroes, ArrayList<Merchant> merchants){
        this.heroes = heroes;
        this.merchants = merchants;
    }

    // Methods
    public String getWarriors(){
        String warriors = "";
        for (int i = 0; i < heroes.size(); i++){
            if (heroes.get(i).getHeroClass().equalsIgnoreCase("Warrior")){
                warriors += heroes.get(i).toString() + "\n";
            }
        }
        return warriors;
    }

    public String getMages(){
        String mages = "";
        for (int i = 0; i < heroes.size(); i++){
            if (heroes.get(i).getHeroClass().equalsIgnoreCase("Mage")){
                mages += heroes.get(i).toString() + "\n";
            }
        }
        return mages;
    }

    public int totalAttack(int power){
        int totalPower = 0;
        for (int i = 0; i < heroes.size(); i++){
            totalPower += heroes.get(i).attack(power);
        }
        return totalPower;
    }

    public String useSpecials(){
        String specials = "";
        for (int i = 0; i < heroes.size(); i++){
            specials += heroes.get(i).useSpecial() + "\n";
        }
        return specials;
    }

    @Override
    public String toString(){
        String stringHeroes = "HEROES:\n";
        String stringMerchants = "MERCHANTS:\n";

        for (int i = 0; i < heroes.size(); i++){
            stringHeroes += heroes.get(i) + "\n";
        }

        for (int i = 0; i < merchants.size(); i++){
            stringMerchants += merchants.get(i) + "\n";
        }
        return stringHeroes + stringMerchants;
    }
}