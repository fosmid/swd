/**
 * Mammal class that extends Animal. Contains the class specific String objects of environment and type, which
 * describe the kind of mammal it is.
 */
abstract class Mammal extends Animal{
    /**
     * String containing the expected biome/environment of the Mammal. e.g., "grasslands", "forests"
     */
    private String environment;
    /**
     * String containing a description of the type of mammal the animal is. e.g., "horse-like grazer", "seashore-dwelling hunter"
     */
    private String type;

    /**
     * Constructor for the Mammal superclass. Sets the four Animal superclass members and
     * it's own two private members.
     * @param name String containing the animal name, for Animal superclass
     * @param age String containing age of animal, for Animal superclass
     * @param noise String containing the type of noise the animal makes for Animal superclass
     * @param food String containing the type of food the animal eats, for Animal superclass
     * @param environment String containing expected animal environment
     * @param type String containing the type of mammal the animal is
     */
    Mammal(String name, String age, String noise, String food, String environment, String type){
        super(name, age, noise, food);
        this.type=type;
        this.environment=environment;
    }

    /**
     * displayAnimal function. Displays class-specific features. Calls the superclass version of the function
     * (in Animal) to display superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println("\t"+ this.getName() + " is a " + this.type + " found in " + this.environment + ".");
        super.displayAnimal();
    }

}
