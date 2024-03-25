/**
 * Main driver class that implements and acquires user input for Unit class and subclasses and
 *
 * @author KJ Foster-Middletom
 */

import javax.management.InvalidAttributeValueException;
import java.util.Objects;
import java.util.Scanner;
import java.lang.Double;

public class Main {
    public static void main(String[] args) throws InvalidAttributeValueException {
        Scanner s = new Scanner(System.in);
        boolean valid;
        String userToUnit;
        String userFromUnit;
        String userQuantity;
        double userFromQuant;

        //read in the quantity for conversion
        while (true) {
            System.out.println("Enter quantity to convert:");
            userQuantity = s.next();
            try{
                userFromQuant = Double.parseDouble(userQuantity);
                break;
            }
            catch(NumberFormatException e){
                System.out.println("Not a valid quantity. Please enter a number:");
                userQuantity = s.next();

            }
        }

        //make sure it's a valid unit; if not, keep asking for input until it is
        while (true) {
            System.out.println("Unit to convert FROM:");
            userFromUnit = s.next();

            if (Unit.isValidUnit(userFromUnit)) {
                break;
            } else {
                System.out.println("Not a valid unit. Please enter valid unit.");
            }
        }

        //get unit to convert to and make sure it's valid. if not valid, keep asking for input until it is.
        while (true) {
            System.out.println("Unit to convert TO:");
            userToUnit = s.next();

            if (Unit.isValidUnit(userToUnit)) {
                break;
            } else {
                System.out.println("Not a valid unit. Please enter valid unit.");
            }
        }
        //user factory method to create object of appropriate Unit subclass
        Unit toUnit = Unit.createUnit(userToUnit);
        Unit fromUnit = Unit.createUnit(userFromUnit);

        //Set the first unit to quantity from user
        fromUnit.setQuantity(userFromQuant);
        //check to make sure the unit types match based on subclass
        valid = false;
        while (!valid) {
            if (Objects.equals(toUnit.getClass(), fromUnit.getClass())) {
                valid = true;
            } else {
                System.out.println("Incompatible types. Must be a " + fromUnit.getClass() + ". Please enter unit to convert TO.");
                userToUnit = s.nextLine();
                toUnit = Unit.createUnit(userToUnit);
            }

        }
        String toUnitName;
        String fromUnitName;
        toUnit.setQuantity(Conversion.convert(fromUnit, toUnit));
        if (toUnit.getPrefix() != null) {toUnitName = toUnit.getPrefix() + toUnit.getUnitName();}
        else toUnitName = toUnit.getUnitName();
        if (fromUnit.getPrefix() != null) {fromUnitName = fromUnit.getPrefix() + fromUnit.getUnitName();}
        else fromUnitName = fromUnit.getUnitName();

        System.out.println(fromUnit.getQuantity()+" "+ fromUnitName + " is "
                + toUnit.getQuantity()+" "+ toUnitName);


    }
}