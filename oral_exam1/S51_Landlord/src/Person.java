/**
 *
 * @author KJ Foster-Middleton
 */
public class Person {
    private String name;

    public Person(){
        setName("George");
    }

    public Person(String name){
        setName(name);
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        if (Door.isAlphabet(name) == true)
        {
            this.name = name;
        }
        else {
            this.name = "George";
        }
    }

    public String toString(){
        return ("I am " + getName());
    }
}
