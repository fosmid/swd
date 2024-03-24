/**
 * VolumeUnit class, a subclass of Unit, represents all allowed units that measure volume.
 * It overrides the abstract method getFactor defined in Unit for providing a base (prefixless)
 * unit interconversion factor appropriate for volume units.
 *
 * @author KJ Foster-Middleton
 */
import java.util.HashMap;
import java.util.Map;

public class VolumeUnit extends Unit{
    //CONSTRUCTORS
    /**
     * One argument constructor. Calls superclass constructor; of subclass for conversion
     * validation.
     * @param unitName String with unit name validated in factory constructor method
     */
    VolumeUnit(String unitName){
        super(unitName);
    }

    /**
     * Two argument constructor. Calls superclass constructor for unitName and prefix.
     * Of subclass for conversion validation.
     * @param unitName String containing the validated volume unit name
     * @param prefix String of the validated prefix
     */
    VolumeUnit(String unitName, String prefix){
        super(unitName, prefix);
        super.setPrefix(prefix);
    }

    //CONVERSION TIME
    /**
     * Map of conversion factors FROM liter TO all available volume base units
     */
   public static Map<String, Double> literTo = new HashMap<>(){{
        put("liter", 1.0);
        put("gallon", 0.264172);
    }};
    /**
     * Map of conversion factors FROM gallon TO all available volume base units
     */
    public static Map<String, Double> gallonTo = new HashMap<>(){{
        put("liter", 3.785412);
        put("gallon", 1.0);
    }};
    /**
     * Map with string of the volume base unit you're converting FROM as keys, mapping to a map
     * with string of the volume base unit you're converting TO as keys for the conversion factor.
     * Functions as a 2D map.
     */
    public static Map<String, Map<String, Double>> conversion = new HashMap<>(){{
        put("liter", literTo);
        put("gallon", gallonTo);
    }};

    /**
     * Method for unit conversion that overrides the abstract method defined in Unit;
     * uses the subclass-appropriate conversion Hashmap to return the inter-unit conversion
     * factor for the two unit names provided.
     * @param fromUnitName String with the name of unit converting FROM
     * @param toUnitName String with the name of unit converting TO
     * @return double of appropriate interconversion factor
     */
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    }

}
