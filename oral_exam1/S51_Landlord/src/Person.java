/**
 * The public Person class represents a basic person,
 * who may live in a House or SmallApartment.
 * It has a private member name and toString method.
 *
 * @author KJ Foster-Middleton
 */
public class Person {
    /**
     * Name of the person.
     */
    protected String name;

    /**
     * Default constructor. If no name is passed in, the person's name is George.
     */
    public Person(){
        setName("George");
    }

    /**
     * Single argument constructor. Calls setter internally for validation.
     * @param name String containing the name of the Person.
     */
    public Person(String name){
        setName(name);
    }

    /**
     * Getter for the name member.
     * @return A string containing the Person's name.
     */
    public String getName(){
        return name;
    }

    /**
     * Setter for the name member. Validates that the string
     * is only alphabetic characters using the public static
     * isAlphabet function from the Door class.
     * @param name A string containing the person's name.
     */
    public void setName(String name){
        if (Door.isAlphabet(name) == true)
        {
            this.name = name;
        }
        else {
            this.name = "George";
        }
    }

    /**
     * toString statement with the Person's name.
     * @return String containing statement "I am (name)."
     */
    public String toString(){
        return ("I am " + getName());
    }
}
