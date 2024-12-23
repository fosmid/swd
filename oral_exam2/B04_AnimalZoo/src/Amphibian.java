/**
 * Amphibian class that extends Animal. Contains the class specific String objects of habitat and
 *
 * describe the kind of reptile it is
 * */
abstract class Amphibian extends Animal{
    /**
     * String containing the order of the Amphibian; for example, Caudata is the order of salamanders
     */
    private String order;
    /**
     * String containing the geographic origin of the Reptile.
     */
    private String habitat;

    /**
     * Constructor for the Amphibian superclass. Sets the four Animal superclass members and
     * it's own two private members.
     * @param name String containing the animal name, for Animal superclass
     * @param age String containing age of animal, for Animal superclass
     * @param noise String containing the type of noise the animal makes for Animal superclass
     * @param food String containing the type of food the animal eats, for Animal superclass
     * @param habitat String containing the favored habitat this amphibian lives in
     * @param order String containing the phylogenetic order of the amphibian
     */
    Amphibian(String name, String age, String habitat, String order, String noise, String food){
        super(name, age, noise, food);
        this.order=order;
        this.habitat = habitat;
    }

    /**
     * Setter for the habitat class, which may change based on species.
     * @param habitat String containing the habitat of the amphibian
     */
    protected void setHabitat(String habitat){
        this.habitat = habitat;
    }

    /**
     * Setter for the origin, which may change based on species or subtype.
     * @param order String containing the phylogenetic order of the amphibian
     */
    protected void setOrder(String order){
        this.order = order;
    }

    /**
     * displayAnimal function. Displays class-specific features. Calls the superclass version of the function
     * (in Animal) to display superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println("\t"+ this.getName() + " is a " + this.order + " that likes to live in  " + this.habitat + ".");
        super.displayAnimal();
    }
}

