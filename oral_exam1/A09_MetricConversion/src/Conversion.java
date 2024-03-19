/**
 * TODO
 * @author KJ Foster-Middleton
 */
import java.util.Objects;

public class Conversion {
    private Conversion(){}

    public static double convert(Unit fromUnit, Unit toUnit){
        double result = fromUnit.getQuantity();
        if (fromUnit.getClass() == toUnit.getClass())
        {
            if (fromUnit.getPrefix() != null){
                result = result * Unit.prefixToBase.get(fromUnit.getPrefix());
            }
            double conversionFactor = fromUnit.getFactor(fromUnit.getUnitName(), toUnit.getUnitName());
            result = result * conversionFactor;

            if (toUnit.getPrefix() != null){
                result = result * Unit.baseToPrefix.get(fromUnit.getPrefix());
            }
            return result;
        }
        else{
            //TODO: invalid unit conversion
        }


    }








}
