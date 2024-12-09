/**
 * Bird class that extends Aves. Has two class-specific animal characteristics, both Strings
 * containing the species of the bird and their species-specific family.
 * Also contains a static array of Strings containing the five allowed species of birds.
 *
 * @author fostermiddleton
 */
public class Bird extends Aves {
    /**
     * String containing the species of the Bird, validated by allowed_species
     */
    private String species;
    /**
     * String containing the taxonomic family of the bird.
     */
    private String family;

    /**
     * Array of strings containing all allowed bird species.
     */
    public static String[] allowed_species = {"Peregrine falcon", "great hornbill", "laughing kookaburra", "rainbow lorikeet", "golden-breasted starling" };

    /**
     * Constructor for the Bird class. Calls the super Aves class to set all Aves objects (and therefore Animal objects)
     *  to the species-specific Aves and Animal attributes.
     * @param name String containing the name of the bird, for the supersuperclass Animal.
     * @param age String containing the age of the bird.
     * @param species String containing the species of the bird., validated through the allowed species array.
     */
    Bird(String name, String age, String species){
        //default values for any bird.
        super(name, age, "twitters", "mealworms", "forests", "10 cm");
        this.species = species;

        if (species == allowed_species[0]){
            this.family ="Falconidae (falcons)";
            this.setHabitat("almost everywhere");
            this.setWingspan("74 to 120 cm");
            this.setFood("a small bird");
            this.setNoise("screeches");
        }
        else if (species == allowed_species[1]){
            this.family ="Bucerotidae (hornbills)";
            this.setHabitat("South Asian tropics");
            this.setWingspan("up to 152 cm");
            this.setFood("chunks of fruit");
            this.setNoise("makes kok noise");
        }
        else if (species == allowed_species[2]){
            this.family ="Alcedinidae (kingfishers)";
            this.setHabitat("western Australian forests");
            this.setWingspan("65 to 75 cm");
            this.setNoise("laughs");
        }
        else if (species == allowed_species[3]){
            //golden breasted starling
            this.family ="Psittaculidae (Old World parrots)";
            this.setHabitat("Australian rainforests");
            this.setWingspan("40 to 45 cm");
            this.setFood("a plate of fruit and flowers");
            this.setNoise("whistles hello");
        }
        else if (species == allowed_species[4]) {
            //golden breasted starling
            this.family = "Sturnidae (starlings)";
            this.setHabitat("African grasslands");
            this.setWingspan("11 to 13 cm");
            this.setFood("mealworms and termites");
            this.setNoise("chirrups");
        }
    }

    /**
     * displayAnimal function. Displays class-specific features. Calls the superclass version of the function
     * (in Animal) to display superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println(this.getName() + " the " + this.getClass().getSimpleName() + " of " + this.getClass().getSuperclass());
        System.out.println("\t"+ this.getName() + " is a " + this.species + " of family " + this.family);
        super.displayAnimal();
    }

}
