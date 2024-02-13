/**
 * Main driver class that implements and acquires user input for Unit.class and subclasses.
 *
 * @author KJ Foster-Middletom
 */

import javax.management.InvalidAttributeValueException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InvalidAttributeValueException {
        Scanner s = new Scanner(System.in);
        boolean valid = false;
        String userToUnit;
        String userFromUnit;

        System.out.println("Enter quantity to convert:");
        Double userFromQuant = s.nextDouble();

        while (!valid){
            System.out.println("Unit to convert FROM:" );
            userFromUnit = s.nextLine();
            if (!Unit.isValidUnit(userFromUnit))
            {
                System.out.println("Not a valid unit. Please enter valid unit.");
            }
            else {
                valid = true;
            }
        }

        valid = false;
        while (!valid){
            System.out.println("Unit to convert TO:" );
            userToUnit = s.nextLine();

            if (!Unit.isValidUnit(userToUnit))
            {
                System.out.println("Not a valid unit. Please enter valid unit.");
            }
            else {
                valid = true;
            }
        }
        //user factory method to create object of appropriate Unit subclass
        Unit toUnit = Unit.createUnit(userToUnit);
        Unit fromUnit = Unit.createUnit(userFromUnit);

        //Set the first unit to quantity from user
        fromUnit.setQuantity(userFromQuant);
        //check to make sure the unit types are appropriate
        valid = false;
        while (!valid)
        {
            if (toUnit.getUnitType() == fromUnit.getUnitType()){
                valid = true;
            }
            else {
                System.out.println("Incompatible types. Must be unit of "+ fromUnit.getUnitType() + ". Please enter unit to convert TO.");
                userToUnit = s.nextLine();
                toUnit = Unit.createUnit(userToUnit);
            }

        }

        Conversion.convert(fromUnit, toUnit);



    }
}