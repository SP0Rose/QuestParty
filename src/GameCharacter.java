public class GameCharacter {
    // Fields
    private String name;
    private int level;

    // Constructor
    public GameCharacter(String name, int level) {
        this.name = name;
        this.level = level;
    }

    // Methods
    public String getName(){
        return name;
    }

    public int getLevel(){
        if (level < 1) {
            return 1;
        } else {
            return level;
        }
    }

    public int attack(int power){
        if (power < 1){
            return 2;
        } else if (power > 10){
            return 20;
        } else {
            return power * 2;
        }
    }

    public String getRole(){
        return "Adventurer";
    }

    @Override
    public String toString(){
        return name + " (Lv " + level + ") - " + getRole();
    }
}