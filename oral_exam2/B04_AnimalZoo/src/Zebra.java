/**
 * Zebra class that extends mammal. Has two class-specific animal characteristics, both Strings
 * containing the species of the zebra and their favorite treat.
 * Also contains a static array of Strings containing the three allowed (and only three existing) species of zebra
 * for validation.
 *
 * @author fostermiddleton
 */
public class Zebra extends Mammal{
    /**
     * String containing the species of the Zebra, selected from the allowed_species list.
     */
    private String species;
    /**
     * String containing the zebra's favorite treat.
     */
    private String fave_treat;

    /**
     * Array of strings containing the only three existing species of zebra, for validation of the species object.
     */
    public static String[] allowed_species = {"mountain zebra", "plains zebra", "Grévy's zebra"};

    /**
     * Constructor for the Zebra class. Calls the super Mammal class and sets all Mammal objects (and therefore Animal objects)
     * to default common zebra values.
     * @param name String containing the zebra's name.
     * @param age String containing the zebra's age, in years.
     * @param species String containing the zebra's species, validated through allowed_species
     * @param treat String containing the zebra's favorite treat.
     */
    Zebra(String name, String age, String species, String treat){
        super(name, age, "brays", "bushels of hay", "open grasslands", "horse-like grazer");
        this.species=species;
        this.fave_treat=treat;
    }


    /**
     * displayAnimal function. Displays class-specific features. Calls the superclass version of the function
     * (in Animal) to display superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println(this.getName() + " the " + this.getClass().getSimpleName() + " of " + this.getClass().getSuperclass());
        System.out.println("\t"+ this.getName() + " is a " + this.species + " who likes getting treats of " + this.fave_treat + ".");
        super.displayAnimal();
    }
}
