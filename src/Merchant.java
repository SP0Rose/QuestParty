public class Merchant extends GameCharacter {
    // Fields
    private String item;

    // Constructor
    public Merchant (String name, int level, String item){
        super(name, level);
        this.item = item;
    }

    // Methods
    public String getItem(){
        return item;
    }

    public String getRole(){
        return "Merchant";
    }

    public String toString(){
        return super.toString() + "\n" + "\t" + "Sells: " + item;

    }
}