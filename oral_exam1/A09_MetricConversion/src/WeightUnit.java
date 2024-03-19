import java.lang.reflect.Array;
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



}
