/**
 *
 * @author KJ Foster-Middleton
 */
import java.util.HashMap;
import java.util.Objects;

public class Conversion {
    private Conversion(){}

    /**
     * Hashmap stories the multiplying factor for prefix conversion to base unit, for use in
     * unit conversion to base unit.
     */
    public static HashMap<String, Double> prefixToBase = new HashMap<String, Double>() {{
        put("milli", 0.0001);
        put("centi", 0.001);
        put("kilo", 1000.0);
    }};
    /**
     * Hashmap stories the multiplying factor for base unit conversion to prefix, for use in
     * unit conversion.
     */
    public static HashMap<String, Double> baseToPrefix = new HashMap<String, Double>() {{
            put("milli", 1000.0);
            put("centi", 100.0);
            put("kilo", 0.0001);
    }};

    /**
     * Conversion method between units; requires same unit type for valid result (i.e.,
     * units must both be either length, weight, or volume)
     * @param fromUnit Unit object containing user-defined quantity and unit to convert from
     * @param toUnit Unit object containing user-defined unit to convert to
     * @return
     */
    public static double convert(Unit fromUnit, Unit toUnit){
        double result = fromUnit.getQuantity();
        if (fromUnit.getClass() == toUnit.getClass())
        {
            if (fromUnit.getPrefix() != null){
                result = result * prefixToBase.get(fromUnit.getPrefix());
            }
            double conversionFactor = fromUnit.getFactor(fromUnit.getUnitName(), toUnit.getUnitName());
            result = result * conversionFactor;

            if (toUnit.getPrefix() != null){
                result = result * baseToPrefix.get(toUnit.getPrefix());
            }
            return result;
        }
        else{
            return -1;
        }
    }








}
