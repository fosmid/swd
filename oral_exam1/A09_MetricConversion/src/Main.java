/**
 * Main driver class that implements and acquires user input for Unit class and subclasses.
 *
 * @author KJ Foster-Middletom
 */

import javax.management.InvalidAttributeValueException;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InvalidAttributeValueException {
        Scanner s = new Scanner(System.in);
        boolean valid = false;
        String userToUnit = null;
        String userFromUnit = null;

        System.out.println("Enter quantity to convert:");
        double userFromQuant = s.nextDouble();

        while (true) {
            System.out.println("Unit to convert FROM:");
            userFromUnit = s.next();

            if (Unit.isValidUnit(userFromUnit)) {
                break;
            } else {
                System.out.println("Not a valid unit. Please enter valid unit.");
            }
        }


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
        //check to make sure the unit types are appropriate
        valid = false;
        while (!valid) {
            if (Objects.equals(toUnit.getClass(), fromUnit.getClass())) {
                valid = true;
            } else {
                System.out.println("Incompatible types. Must be a" + fromUnit.getClass() + ". Please enter unit to convert TO.");
                userToUnit = s.nextLine();
                toUnit = Unit.createUnit(userToUnit);
            }

        }

        toUnit.setQuantity(Conversion.convert(fromUnit, toUnit));

        System.out.println(fromUnit.getQuantity()+" "+fromUnit.getUnitName() + " is "
                + toUnit.getQuantity()+" "+toUnit.getUnitName());


    }
}