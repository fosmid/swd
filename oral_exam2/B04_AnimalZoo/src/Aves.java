/**
 * Aves class that extends Animal. Contains the class specific String objects of wingspan and habitat, which
 * describe the kind of avian it is.
 */
abstract class Aves extends Animal{
    /**
     * String containing the expected wingspan of the avian, including units.
     */
    private String wingspan;
    /**
     * String containing the expected habitat of the avian, e.g. "Floridian wetlands"
     */
    private String habitat;
    /**
     * Constructor for the Aves (avian) superclass. Sets the four Animal superclass members and
     * it's own two private members.
     * @param name String containing the animal name, for Animal superclass
     * @param age String containing age of animal, for Animal superclass
     * @param noise String containing the type of noise the animal makes for Animal superclass
     * @param food String containing the type of food the animal eats, for Animal superclass
     * @param habitat String containing the general region and biome the avian may be found in
     * @param wingspan String containing the wingspan range, including units
     */
    Aves(String name, String age, String noise, String food, String habitat, String wingspan){
        super(name, age, noise, food);
        this.wingspan = wingspan;
        this.habitat = habitat;
    }

    /**
     * Setter for the habitat object, which may change based on species or subtype.
     * @param habitat
     */
    protected void setHabitat(String habitat){
        this.habitat = habitat;
    }

    /**
     * Setter for the wingspan object, which may change based on species or subtype.
     * @param wingspan
     */
    protected void setWingspan(String wingspan){
        this.wingspan=wingspan;
    }

    /**
     * displayAnimal function. Displays class-specific features. Calls the superclass version of the function
     * (in Animal) to display superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println("\t"+ "They live in " + this.habitat + " and have a wingspan of " + this.wingspan);
        super.displayAnimal();

    }
}
