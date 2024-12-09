/**
 * Snake class that extends reptile. Has two private String members and a public static string array for species validation.
 *
 * @author fostermiddleton
 */
public class Snake extends Reptile {
    /**
     * String containing the length of the snake, including units.
     */
    private String length;
    /**
     * String containing the species of the snake, validated through the allowed_species array.
     */
    private String species;

    /**
     * Array of strings containing the four allowed species of snakes in the zoo.
     */
    public static String[] allowed_species = {"boa constrictor", "hognose", "green tree snake", "Grand Canyon rattlesnake"};

    /**
     * Constructor for the Snake class. Calls the super Repitle class to set all Reptile objects (and therefore Animal objects)
     *  to the species-specific Reptile and Animal attributes.
     * @param name String containing the name of the snake, for the supersuperclass Animal.
     * @param age String containing the age of the snake.
     * @param length String containing the length of the snake, including units.
     * @param species String containing the species of the snake, validated through the allowed species array.
     */
    Snake(String name, String age, String length, String species){
        //sets default values for snakes
        super(name, age, "trees", "green", "hisses", "small rodents");
        this.length=length;
        this.species=species;

        if (species == allowed_species[0]){
            this.setOrigin("South America");
            this.setColor("saddle-patterned brown");
        }
        else if (species == allowed_species[1]){
            this.setOrigin("North America");
            this.setColor("spotted orange");
        }
        else if (species == allowed_species[2]){
            this.setOrigin("Australia");
            this.setColor("solid dark green");
        }
        else if (species == allowed_species[3]){
            this.setOrigin("North America");
            this.setColor("blotched pink");
        }

    }

    /**
     * displayAnimal function. Displays the introductory information (name, class, superclass) and
     * then class-specific features. Calls the superclass version of the function to display
     * superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println(this.getName() + " the " + this.getClass().getSimpleName() + " of " + this.getClass().getSuperclass());
        System.out.println("\t"+ this.getName() + " is a " + this.species + " about " + this.length + " long.");
        super.displayAnimal();
    }
}
