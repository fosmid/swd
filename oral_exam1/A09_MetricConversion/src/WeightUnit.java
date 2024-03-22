/**
 * WeightUnit class, a subclass of Unit, represents all allowed units that measure weight or mass.
 * It overrides the abstract method getFactor defined in Unit for providing a base (prefixless)
 * unit interconversion factor appropriate for weight units.
 *
 * @author KJ Foster-Middleton
 */
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;

public class WeightUnit extends Unit{
    //CONSTRUCTORS - no constructors with quant because quantity is set after unit creation.
    /**
     * Single argument constructor.
     * @param unitName String with unit name
     */
    public WeightUnit(String unitName){
        super(unitName);
    }

    /**
     * Two argument constructor. Simply calls the super constructor, but is of
     * WeightUnit type for conversion validation
     * @param unitName String containing user defined unit name
     * @param prefix String for the user defined prefix pulled from user input
     */
    WeightUnit(String unitName, String prefix){
        super(unitName, prefix);
    }


    /**
     *Map of conversion factors FROM pound TO all available weight/mass base units
     */
    private static Map<String, Double> poundTo = new HashMap<>(){{
        put("pound", 1.0);
        put("gram", 453.5924);
        put("ton", 0.0005);
    }};
    /**
     * Map of conversion factors FROM ton TO all available weight/mass base units
     */
    private static Map<String, Double> tonTo = new HashMap<>(){{
        put("pound",2000.0);
        put("gram", 907184.7);
        put("ton", 1.0);}
    };
    /**
     * Map of conversion factors FROM gram TO all available weight/mass base units
     */
    private static Map<String, Double> gramTo = new HashMap<>(){{
        put("pound", 0.002204623);
        put("gram", 1.0);
        put("ton", 0.0000011023);
    }};
    /**
     * Map with string of the weight base unit you're converting FROM as keys, mapping to a map
     * with string of the weight base unit you're converting TO as keys for the conversion factor.
     * Functions as a 2D map.
     */
    private static Map<String, Map<String, Double>> conversion = new HashMap<>(){{
        put("gram", gramTo);
        put("pound", poundTo);
        put("ton", tonTo);
    }};

    /**
     * Method for unit conversion that overrides the abstract method defined in Unit;
     * uses the subclass-appropriate conversion Hashmap to return the inter-unit conersion
     * factor for the two unit names provided.
     * @param fromUnitName String with the name of unit converting FROM
     * @param toUnitName String with the name of unit converting TO
     * @return double of appropriate interconversion factor
     */
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };

}
