public class Champion extends Hero {
    // Fields
    private String specialMove;

    // Constructor
    public Champion(String name, int level, String heroClass, int heroId, String specialMove){
        super(name, level, heroClass, heroId);
        this.specialMove = specialMove;
    }

    // Methods
    public String getSpecialMove(){
        return specialMove;
    }

    @Override
    public String getRole(){
        return "Champion " + super.getRole();
    }

    @Override
    public int attack(int power){
        return super.attack(power) + 5;
    }

    @Override
    public String useSpecial(){
        return getName() + " uses " + specialMove + "!";
    }

    @Override
    public String toString(){
        return super.toString() + "\n" + "\t" + "Special: " + specialMove;
    }
}