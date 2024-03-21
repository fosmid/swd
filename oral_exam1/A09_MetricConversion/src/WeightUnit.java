/**
 *
 *
 * @author KJ Foster-Middleton
 */
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;

public class WeightUnit extends Unit{

    WeightUnit(String unitName){
        super(unitName);

    }
    WeightUnit(String unitName, String prefix){
        super(unitName);
        super.setUnitAbbrev(prefix);
    }

    WeightUnit(String unitName, double quant){
        super(unitName,quant);
    }

    WeightUnit(String unitName, String prefix, double quant){
        super(unitName,quant);
        super.setUnitAbbrev(prefix);

    }

    //TODO: CONVERSION FACTORS

    public static Map<String, Double> poundTo = new HashMap<>(){{
        put("pound", 1.0);
        put("gram", 453.5924);
        put("ton", 0.0005);
    }};
    public static Map<String, Double> tonTo = new HashMap<>(){{
        put("pound",2000.0);
        put("gram", 907184.7);
        put("ton", 1.0);}
    };
    public static Map<String, Double> gramTo = new HashMap<>(){{
        put("pound", 0.002204623);
        put("gram", 1.0);
        put("ton", 0.0000011023);
    }};

    public static Map<String, Map<String, Double>> conversion = new HashMap<>(){{
        put("gram", gramTo);
        put("pound", poundTo);
        put("ton", tonTo);
    }};
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };

}
