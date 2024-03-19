/**
 * The public Landlord class represents a landlord with a name who owns
 * a maximum of 10 SmallApartments. ,
 * It has default and one argument constructors and three public methods.
 *
 * @author KJ Foster-Middleton
 */

import java.util.ArrayList;

public class Landlord extends Person{
    /**
     * ArrayList containing all of the apartments that the Landlord owns.
     */
    ArrayList<SmallApartment> ownedApartments;

    /**
     * Default constructor that sets the name in the superclass Person
     * to an arbitrary default of "Jerry", and instantiates the ownedApartments object
     * to a new arraylist. Arraylist is empty until added to with addApartment function.
     */
    Landlord(){
        super("Jerry");
        ownedApartments = new ArrayList<>();
    }

    /**
     * One argument constructor that sets the name in the superclass Person
     * to the passed-in string, and instantiates the ownedApartments object
     * to a new arraylist.
     * @param llName
     */
    Landlord(String llName){
        super(llName);
        ownedApartments = new ArrayList<>();
    }

    /**
     * Adds a SmallApartment to the landlord's ownedApartments arraylist
     * after ensuring that the arraylist is less than 10 SmallApartments long.
     * If it already contains 10 apartments, it reads out an error.
     * @param apartment A SmallApartment owned by the Landlord.
     */
    public void addApartment(SmallApartment apartment){
        if (ownedApartments.size()<10)
        {
            this.ownedApartments.add(apartment);
        }
        else {
            System.out.println("Max number of apartments owned reached.");
        }
    }

    /**
     * Gets the current size of the private object ownedApartments
     * @return an integer of the size of the ownedApartments arraylist
     */
    public int numOwned(){
        return ownedApartments.size();
    }

    /**
     * Overrides toString method to produce statement describing
     * The landlord's name and how many apartments they own.
     * @return a string stating door color in first person.
     */
    public String toString()
    {
        return ("The landlord's name is " + getName() + " and they own " + ownedApartments.size() + " apartments.");

    }
}
