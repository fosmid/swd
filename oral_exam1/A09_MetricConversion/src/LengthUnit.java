/**
 * LengthUnit class, a subclass of Unit, represents all allowed units that measure length or distance.
 * It overrides the abstract method getFactor defined in Unit for providing a base (prefixless)
 * unit interconversion factor appropriate for length units.
 *
 * @author KJ Foster-Middleton
 */
import java.util.HashMap;
import java.util.Map;

public class LengthUnit extends Unit {
    /**
     * TODO FILL OUT
     * @param unitName
     */
    LengthUnit(String unitName) {
        super(unitName);
    }

    /**
     * TODO THIS
     * @param unitName
     * @param prefix
     */
    LengthUnit(String unitName, String prefix) {
        super(unitName, prefix);
    }

    //CONVERSION FACTORS
    /**
     * Map of conversion factors FROM meter TO all available length base units
     */
    public static HashMap<String, Double> meterTo = new HashMap<>() {{
        put("meter", 1.0);
        put("inch", 39.37008);
        put("foot", 3.28084);
        put("mile", 0.0006213712);
    }};
    /**
     * Map of conversion factors FROM inch TO all available length base units
     */
    public static HashMap<String, Double> inchTo = new HashMap<>() {{
            put("meter", 0.0254);
            put("inch", 1.0);
            put("foot", 0.08333333);
            put("mile", 0.0000157828);
    }};
    /**
     * Map of conversion factors FROM foot TO all available length base units
     */
    public static HashMap<String, Double> footTo = new HashMap<>() {{
        put("meter", 0.3048);
        put("inch", 12.0);
        put("foot", 1.0);
        put("mile", 0.000189394);
    }};
    /**
     * Map of conversion factors FROM mile TO all available length base units
     */
    public static HashMap<String, Double> mileTo = new HashMap<>() {{
        put("meter", 1609.344);
        put("inch", 63360.0);
        put("foot", 5280.0);
        put("mile", 1.0);
    }};
    /**
     * Map with string of the length base unit you're converting FROM as keys, mapping to a map
     * with string of the length base unit you're converting TO as keys for the conversion factor.
     * Functions as a 2D map.
     */
    public static HashMap<String, Map<String, Double>> conversion = new HashMap<>() {{
        put("meter", meterTo);
        put("inch", inchTo);
        put("foot", footTo);
        put("mile", mileTo);
    }};
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };
}

