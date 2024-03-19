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
        literTo.put("liter", 1.0);
        literTo.put("gallon", 0.264172);
    }};
    public static Map<String, Double> gallonTo = new HashMap<>(){{
        gallonTo.put("liter", 3.785412);
        gallonTo.put("gallon", 1.0);
    }};

    public static Map<String, Map<String, Double>> conversion = new HashMap<>(){
        {
            conversion.put("liter", literTo);
            conversion.put("gallon", gallonTo);
        }};
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };

}
