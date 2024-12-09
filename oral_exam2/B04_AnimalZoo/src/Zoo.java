import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;


/**
 * Main Zoo class that, upon instantiation, autopopulates the list of animals with four
 * predetermined animals of each Animal-derived subtype. Also contains methods for
 * manipulating and viewing the animals arraylist.
 *
 * @author fostermiddleton
 */
public class Zoo {

    /**
     * ArrayList of all Animals in  the zoo. Polymorphism allows this to be any of the derived classes of Animal.
     */
    private final ArrayList<Animal> animals;

    /**
     * Default constructor for the Zoo. Upon instantiation, populates the animals list with four animals,
     * a Bird, Zebra, Lion, and Snake.
     */
    Zoo(){
        animals = new ArrayList<>();
        animals.add(new Bird("Sweetie", "7", Bird.allowed_species[0]));
        animals.add(new Zebra("Fiona", "16", Zebra.allowed_species[1], "apples"));
        animals.add(new Lion("Jeremy", "10", "male", "old tires"));
        animals.add(new Snake("Popcorn", "2", "14 in", "hognose"));
    }

    /**
     * Adds an Animal to the Zoo arraylist.
     * @param animal Animal class object that contains appropriate information for that type, to be added to the arraylist.
     */
    public void addAnimal(Animal animal){
        animals.add(animal);
    }

    /**
     * Returns the animals arraylist for listing.
     * @return animals, the Zoo's arraylist of all animals.
     */
    public ArrayList<Animal> getList(){ return animals;};

    /**
     * Calls the feedAnimal method for the animal specified.
     * @param index Integer of the index in the animals arraylist the animal to be fed is located
     */
    public void feedAnimal(int index){
        animals.get(index).feedAnimal();
    }


}
