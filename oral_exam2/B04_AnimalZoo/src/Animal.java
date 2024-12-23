/**
 * This class serves as a base for all other animal types. Each animal makes a noise, eats a food,
 * has a name, and age. This class also has methods feedAnimal that displays the animal's response
 * to feeding and displayAnimal which displays its basic four characteristics
 *
 * @author fostermiddleton
 */
abstract class Animal {
    /**
     * String containing the noise the animal makes. Should be present tense, eg. "hisses", "roars"
     */
    private String noise;
    /**
     * String containing the animal's typical food. Should start with "a/an" if singular or be plural
     */
    private String food;
    /**
     * String containing the animal's name.
     */
    private String name;
    /**
     * String containing the animal's age. Should be numerical, in terms of years.
     */
    private String age;

    Animal(String name, String age, String given_noise, String given_food){
        this.name=name;
        this.age=age;
        noise = given_noise;
        food = given_food;
    }

    /**
     * Setter for the noise object of this class, accessible to all child and grandchild classes.
     * @param noise String containing the expected noise of the animal.
     */
    protected void setNoise(String noise){
        this.noise=noise;
    }

    /**
     * Setter for the food object of this class, accessible to all child and grandchild classes.
     * @param food String containing the expected noise of the animal.
     */
    protected void setFood(String food){
        this.food=food;
    }

    /**
     * Getter for the name object.
     * @return string containing the animal's name
     */
    public String getName(){ return name;}

    /**
     * Displays the animal's name, food eaten, and response to feeding (noise)
     */
    public void feedAnimal(){
        System.out.println(this.name + " the " + this.getClass().getSimpleName() + " eats " + this.food + " and then " + this.noise + ".");
    }

    /**
     * Displays basic animal information, including their name, age, food, and noise made in a nice sentence structure.
     */
    public void displayAnimal(){
        System.out.println("\t" + this.name + " is " + this.age + " years old, eats " + this.food + ", and " + this.noise + ".");
    }
}
