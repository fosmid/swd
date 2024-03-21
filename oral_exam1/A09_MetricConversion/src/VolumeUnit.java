/**
 *
 *
 * @author KJ Foster-Middleton
 */
import java.util.HashMap;
import java.util.Map;

public class VolumeUnit extends Unit{

    VolumeUnit(String unitName){
        super(unitName);

    }
    VolumeUnit(String unitName, String prefix){
        super(unitName);
        super.setUnitAbbrev(prefix);
    }

    VolumeUnit(String unitName, double quant){
        super(unitName,quant);
    }

    VolumeUnit(String unitName, String prefix, double quant){
        super(unitName,quant);
        super.setUnitAbbrev(prefix);

    }
    //CONVERSION TIME

   public static Map<String, Double> literTo = new HashMap<>(){{
        put("liter", 1.0);
        put("gallon", 0.264172);
    }};
    public static Map<String, Double> gallonTo = new HashMap<>(){{
        put("liter", 3.785412);
        put("gallon", 1.0);
    }};

    public static Map<String, Map<String, Double>> conversion = new HashMap<>(){{
        put("liter", literTo);
        put("gallon", gallonTo);
    }};

    /**
     *
     * @param fromUnitName
     * @param toUnitName
     * @return
     */
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };

}
