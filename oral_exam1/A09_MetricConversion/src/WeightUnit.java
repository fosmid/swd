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
    //CONSTRUCTORS - no constructors with quant because quanttiy is set after unit creation.
    /**
     * Single argument constructor.
     * @param unitName String with unit name
     */
    public WeightUnit(String unitName){
        super(unitName);
    }

    /**
     *
     * @param unitName
     * @param prefix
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
     * with string of the weight base unit you're converting TO as keys. Functions as a 2D map.
     */
    private static Map<String, Map<String, Double>> conversion = new HashMap<>(){{
        put("gram", gramTo);
        put("pound", poundTo);
        put("ton", tonTo);
    }};

    /**
     * Gets appropriate conversion factor from the conversion hashmap
     * @param fromUnitName
     * @param toUnitName
     * @return Double with the appropriate conversion factor between weight units
     */
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };

}
