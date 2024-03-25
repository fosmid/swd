/**
 * Conversion class with only static methods for interconverting Unit subclasses between each other.
 * Contains two static hashmaps mapping the prefix name to the quantity (relative to 1), and one static
 * method convert for calculating the actual inter-Unit conversion.
 * @author KJ Foster-Middleton
 */
import java.text.DecimalFormat;
import java.util.HashMap;

public class Conversion {
    private Conversion(){}

    /**
     * Hashmap stories the multiplying factor for prefix conversion to base unit, for use in
     * unit conversion to base unit. Relative to 1 base unit, i.e. 1 milli-unit is 0.0001 base unit.
     */
    public static HashMap<String, Double> prefixToBase = new HashMap<>() {{
        put("milli", 0.001);
        put("centi", 0.01);
        put("kilo", 1000.0);
    }};
    /**
     * Hashmap stories the multiplying factor for base unit conversion to prefix, for use in
     * unit conversion. Relative to 1 base unit, i.e. 1 base unit is 1000.0 milli-units.
     */
    public static HashMap<String, Double> baseToPrefix = new HashMap<>() {{
        put("milli", 1000.0);
        put("centi", 100.0);
        put("kilo", 0.001);
    }};

    /**
     * Conversion method between units; requires same unit type for valid result (i.e.,
     * units must both be either length, weight, or volume)
     * @param fromUnit Unit object containing user-defined quantity and unit to convert from
     * @param toUnit Unit object containing user-defined unit to convert to
     * @return double integer, result after conversion from one unit to the other
     */
    public static double convert(Unit fromUnit, Unit toUnit){
        Double result = fromUnit.getQuantity();
        //make absolutely sure they're the same class of unit
        if (fromUnit.getClass() == toUnit.getClass())
        {
            //prefix -> base -> conversion factor -> base -> prefix
            //if there's a prefix, convert to base unit
            if (fromUnit.getPrefix() != null){
                result = result * prefixToBase.get(fromUnit.getPrefix());
            }
            //pull appropriate conversion factor from 2D hashmaps in each unit subclass
            double conversionFactor = fromUnit.getFactor(fromUnit.getUnitName(), toUnit.getUnitName());
            result = result * conversionFactor;

            //if the unit we're converting to has a prefix, convert base to prefix quantity
            if (toUnit.getPrefix() != null){
                result = result * baseToPrefix.get(toUnit.getPrefix());
            }
            if (result.toString().indexOf('E') != -1){
                DecimalFormat dfSci = new DecimalFormat("0.####E0#");
                dfSci.setMaximumFractionDigits(4);
                result = Double.parseDouble(dfSci.format(result));
            }
            else{
                DecimalFormat df = new DecimalFormat("#.####");
                df.setMaximumFractionDigits(4);
                result = Double.parseDouble(df.format(result));
            }

            return result;
        }
        else{
            //error value if they're not the same unit subclass
            return -1;
        }
    }








}
