/**
 * Reptile class that extends Animal. Contains the class specific String objects of color and origin, which
 * describe the kind of reptile it is.
 */
abstract class Reptile extends Animal{
    /**
     * String containing the descriptive color of the Reptile
     */
    private String color;
    /**
     * String containing the geographic origin of the Reptile.
     */
    private String origin;

    /**
     * Constructor for the Reptile superclass. Sets the four Animal superclass members and
     * it's own two private members.
     * @param name String containing the animal name, for Animal superclass
     * @param age String containing age of animal, for Animal superclass
     * @param noise String containing the type of noise the animal makes for Animal superclass
     * @param food String containing the type of food the animal eats, for Animal superclass
     * @param color String containing expected reptile color
     * @param origin String containing the geographical origin of the reptile
     */
    Reptile(String name, String age, String origin, String color, String noise, String food){
        super(name, age, noise, food);
        this.color=color;
        this.origin = origin;
    }

    /**
     * Setter for the color class, which may change based on species.
     * @param color String containing the color of the reptile
     */
    protected void setColor(String color){
        this.color=color;
    }

    /**
     * Setter for the origin, which may change based on species or subtype.
     * @param origin
     */
    protected void setOrigin(String origin){
        this.origin = origin;
    }

    /**
     * displayAnimal function. Displays class-specific features. Calls the superclass version of the function
     * (in Animal) to display superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println("\t"+ this.getName() + " is found in " + this.origin + " and is usually a " + this.color + ".");
        super.displayAnimal();
    }
}
