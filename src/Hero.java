public class Hero extends GameCharacter {
    // Fields
    private int heroId;
    private String heroClass;

    // Constructor
    public Hero(String name, int level, String heroClass, int heroId){
        super(name, level);
        if (!heroClass.equalsIgnoreCase("Warrior") && !heroClass.equalsIgnoreCase("Mage")){
            this.heroClass = "Warrior";
        } else {
            this.heroClass = heroClass;
        }
        this.heroId = heroId;
    }

    // Methods
    public int getHeroId(){
        return heroId;
    }

    public String getHeroClass(){
        if (heroClass.equalsIgnoreCase("Warrior")){
            return "Warrior";
        } else {
            return "Mage";
        }
    }

    @Override
    public int getLevel() {
        return super.getLevel();
    }

    @Override
    public String getRole(){
        return heroClass;
    }

    @Override
    public int attack(int power){
        return super.attack(power) * 2;
    }

    public String useSpecial(){
        return getName() + " has no special move.";
    }

    @Override
    public String toString(){
        return "#" + heroId + " " + super.toString();
    }
}