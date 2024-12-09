/**
 * Lion class derived from Mammal, which is derived from Animal.Contains two private members,
 * String gender that stores the gender of the Lion and String fave_toy that stores it's favorite toy.
 *
 * @author fostermiddleton
 */
public class Lion extends Mammal{
    /**
     * String that stores the gender of the lion. Acceptable values are male or female.
     */
    private String gender;
    /**
     * String that stores the name of the  lion's favorite toy.
     */
    private String fave_toy;

    /**
     * Constructor for Lion class with four parameters. Calls the superclass construcotr (mammal)
     * to instantiate default Lion values, in addition to name and age.
     * @param name String containing the name of the Lion.
     * @param age String containing the age of the Lion. Should be numeric
     * @param gender String containing the gender of the lion. Should be male or female.
     * @param fave_toy String with the Lion's favorite toy.
     */
    Lion(String name, String age, String gender, String fave_toy){
        super(name, age, "roars", "a hunk of raw meat", "grasslands", "big cat predator");
        this.gender=gender;
        this.fave_toy = fave_toy;
    }

    /**
     * displayAnimal function. Displays the introductory information (name, class, superclass) and
     * then class-specific features. Calls the superclass version of the function to display
     * superclass specific features.
     */
    @Override
    public void displayAnimal(){
        System.out.println(this.getName() + " the " + this.getClass().getSimpleName() + " of " + this.getClass().getSuperclass());
        System.out.println("\t"+ this.getName() + " is a " + this.gender + " who likes playing with " + this.fave_toy);
        //call the superclass version of this function.
        super.displayAnimal();
    }

}
