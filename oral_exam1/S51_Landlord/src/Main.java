/**
 * Main driver class that implements Landlord.java, Person.java,
 * House.java, SmallApartment.java, and Door.java.
 *
 * @author KJ Foster-Middletom
 */
public class Main {
    public static void main(String[] args) {
        Landlord landlord = new Landlord();

        SmallApartment apt1 = new SmallApartment(1, "Jose");
        SmallApartment apt2 = new SmallApartment(2,"Joe");
        SmallApartment apt3 = new SmallApartment(3,"Anna");

        landlord.addApartment(apt1);
        landlord.addApartment(apt2);
        landlord.addApartment(apt3);

        System.out.println(landlord);
        for (SmallApartment apt : landlord.ownedApartments){
            System.out.println(apt);
        }

    }
}