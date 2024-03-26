import com.sun.jdi.InvalidTypeException;

import javax.management.InvalidAttributeValueException;
import java.util.Objects;
import java.util.Scanner;
import java.lang.Double;

/**
 * Main driver class that implements and acquires user input for Unit class and subclasses and
 *
 * @author KJ Foster-Middletom
 */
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
                System.out.println("Not a valid quantity.");
                continue;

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
        Unit fromUnit = Unit.createUnit(userFromUnit);
        Unit toUnit;
        //get unit to convert to and make sure it's valid. if not valid, keep asking for input until it is.
        while (true) {
            System.out.println("Unit to convert TO:");
            userToUnit = s.next();

            try{
                toUnit = Unit.createUnit(userToUnit);
                if (fromUnit.getClass() == toUnit.getClass()){
                    break;
                }
                else{
                    throw new InvalidTypeException();
                }
            }
            //if they're not of the same type
            catch(InvalidTypeException e){
                System.out.println("Incompatible types. Must be of " + fromUnit.getClass() + ". Please enter unit to convert TO:");
            }
            //if the unit is invalid
            catch(InvalidAttributeValueException e){
                System.out.println("Not a valid unit. Please enter valid unit of " + fromUnit.getClass());
            }
        }
        //user factory method to create object of appropriate Unit subclass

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